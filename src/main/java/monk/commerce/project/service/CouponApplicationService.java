package monk.commerce.project.service;

import lombok.RequiredArgsConstructor;
import monk.commerce.project.dto.ApplicableCouponResponseDTO;
import monk.commerce.project.dto.CartDTO;
import monk.commerce.project.dto.UpdatedCartResponseDTO;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.exception.CouponNotFoundException;
import monk.commerce.project.repository.CouponRepository;
import monk.commerce.project.strategy.CouponStrategy;
import monk.commerce.project.strategy.CouponStrategyFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CouponApplicationService {

    private final CouponRepository couponRepository;
    private final CouponStrategyFactory strategyFactory;

    public List<ApplicableCouponResponseDTO> findApplicableCoupons(CartDTO cart) {

        return couponRepository.findAll().stream()
                .filter(Coupon::isActive)
                .filter(this::isNotExpired)
                .filter(c -> strategyFactory.getStrategy(c.getType()).isApplicable(c, cart))
                .map(c -> {
                    UpdatedCartResponseDTO result =
                            strategyFactory.getStrategy(c.getType()).applyDiscount(c, cart);
                    return new ApplicableCouponResponseDTO(c.getId(), c.getType(),
                            result.getTotalDiscount());
                })
                .toList();
    }

    public UpdatedCartResponseDTO applyCoupon(UUID couponId, CartDTO cart) {

        Coupon coupon = couponRepository.findById(couponId)
                .orElseThrow(() -> new CouponNotFoundException("Coupon not found"));

        if (!coupon.isActive())
            throw new IllegalStateException("Coupon is inactive");

        if (!isNotExpired(coupon))
            throw new IllegalStateException("Coupon expired");

        if (coupon.getUsedCount() >= coupon.getMaxUsage())
            throw new IllegalStateException("Coupon usage limit exceeded");

        CouponStrategy strategy = strategyFactory.getStrategy(coupon.getType());

        if (!strategy.isApplicable(coupon, cart))
            throw new IllegalStateException("Coupon not applicable");

        UpdatedCartResponseDTO response = strategy.applyDiscount(coupon, cart);

        coupon.setUsedCount(coupon.getUsedCount() + 1);
        couponRepository.save(coupon);

        return response;
    }

    private boolean isNotExpired(Coupon coupon) {
        return coupon.getExpiryDate() == null ||
                !coupon.getExpiryDate().isBefore(LocalDate.now());
    }
}


