package monk.commerce.project.service;

import lombok.RequiredArgsConstructor;
import monk.commerce.project.dto.CouponRequestDTO;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.exception.CouponNotFoundException;
import monk.commerce.project.repository.CouponRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository repository;

    public Coupon create(CouponRequestDTO dto) {
        Coupon coupon = new Coupon();
        coupon.setType(dto.getType());
        coupon.setDetailsJson(dto.getDetailsJson());
        coupon.setExpiryDate(dto.getExpiryDate());
        return repository.save(coupon);
    }

    public Coupon update(UUID id, CouponRequestDTO dto) {
        Coupon c = findById(id);
        c.setType(dto.getType());
        c.setDetailsJson(dto.getDetailsJson());
        c.setExpiryDate(dto.getExpiryDate());
        return repository.save(c);
    }

    public List<Coupon> findAll() {
        return repository.findAll();
    }

    public Coupon findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new CouponNotFoundException("Coupon not found"));
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
