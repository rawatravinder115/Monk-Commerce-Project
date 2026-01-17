package monk.commerce.project.strategy;

import monk.commerce.project.dto.*;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.util.JsonUtil;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class BxGyCouponStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, CartDTO cart) {

        BxGyDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), BxGyDetails.class);

        int buyQty = cart.getItems().stream()
                .filter(i -> details.getBuyProducts().stream()
                        .anyMatch(bp -> bp.getProductId().equals(i.getProductId())))
                .mapToInt(CartItemDTO::getQuantity)
                .sum();

        int requiredQty = details.getBuyProducts().stream()
                .mapToInt(ProductQuantity::getQuantity)
                .sum();

        return buyQty >= requiredQty;
    }

    @Override
    public UpdatedCartResponseDTO applyDiscount(Coupon coupon, CartDTO cart) {

        BxGyDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), BxGyDetails.class);

        double totalPrice = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        int maxApplicableTimes = calculateMaxApplicableTimes(cart, details);
        int freeItemsAllowed = Math.min(details.getRepetitionLimit(), maxApplicableTimes);

        List<UpdatedCartItemDTO> updatedItems = new ArrayList<>();
        Map<Long, Integer> freeQtyMap = new HashMap<>();

        List<CartItemDTO> eligibleFreeItems = cart.getItems().stream()
                .filter(item -> details.getGetProducts().stream()
                        .anyMatch(gp -> gp.getProductId().equals(item.getProductId())))
                .sorted(Comparator.comparingDouble(CartItemDTO::getPrice))
                .toList();

        for (CartItemDTO item : eligibleFreeItems) {
            if (freeItemsAllowed <= 0) break;

            int freeQty = Math.min(item.getQuantity(), freeItemsAllowed);
            freeQtyMap.put(item.getProductId(), freeQty);
            freeItemsAllowed -= freeQty;
        }

        double totalDiscount = 0;

        for (CartItemDTO item : cart.getItems()) {
            int freeQty = freeQtyMap.getOrDefault(item.getProductId(), 0);
            double discount = freeQty * item.getPrice();
            totalDiscount += discount;

            updatedItems.add(new UpdatedCartItemDTO(
                    item.getProductId(),
                    item.getQuantity() + freeQty,
                    item.getPrice(),
                    discount
            ));
        }

        return new UpdatedCartResponseDTO(
                updatedItems,
                totalPrice,
                totalDiscount,
                totalPrice - totalDiscount
        );
    }

    private int calculateMaxApplicableTimes(CartDTO cart, BxGyDetails details) {

        int buyQty = cart.getItems().stream()
                .filter(i -> details.getBuyProducts().stream()
                        .anyMatch(bp -> bp.getProductId().equals(i.getProductId())))
                .mapToInt(CartItemDTO::getQuantity)
                .sum();

        int requiredQty = details.getBuyProducts().stream()
                .mapToInt(ProductQuantity::getQuantity)
                .sum();

        return buyQty / requiredQty;
    }
}




