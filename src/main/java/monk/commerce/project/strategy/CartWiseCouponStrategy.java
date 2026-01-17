package monk.commerce.project.strategy;

import monk.commerce.project.dto.*;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.util.JsonUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CartWiseCouponStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, CartDTO cart) {
        CartWiseDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), CartWiseDetails.class);

        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        return total > details.getThreshold();
    }

    @Override
    public UpdatedCartResponseDTO applyDiscount(Coupon coupon, CartDTO cart) {

        CartWiseDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), CartWiseDetails.class);

        double totalPrice = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        double totalDiscount = totalPrice * details.getDiscount() / 100;

        List<UpdatedCartItemDTO> updatedItems = new ArrayList<>();

        for (CartItemDTO item : cart.getItems()) {
            double itemTotal = item.getPrice() * item.getQuantity();
            double itemDiscount = (itemTotal / totalPrice) * totalDiscount;

            updatedItems.add(new UpdatedCartItemDTO(
                    item.getProductId(),
                    item.getQuantity(),
                    item.getPrice(),
                    itemDiscount
            ));
        }

        return new UpdatedCartResponseDTO(
                updatedItems,
                totalPrice,
                totalDiscount,
                totalPrice - totalDiscount
        );
    }
}



