package monk.commerce.project.strategy;

import monk.commerce.project.dto.*;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.util.JsonUtil;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductWiseCouponStrategy implements CouponStrategy {

    @Override
    public boolean isApplicable(Coupon coupon, CartDTO cart) {
        ProductWiseDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), ProductWiseDetails.class);

        return cart.getItems().stream()
                .anyMatch(i -> i.getProductId().equals(details.getProductId()));
    }

    @Override
    public UpdatedCartResponseDTO applyDiscount(Coupon coupon, CartDTO cart) {

        ProductWiseDetails details =
                JsonUtil.fromJson(coupon.getDetailsJson(), ProductWiseDetails.class);

        double totalPrice = 0;
        double totalDiscount = 0;

        List<UpdatedCartItemDTO> updatedItems = new ArrayList<>();

        for (CartItemDTO item : cart.getItems()) {
            double itemTotal = item.getPrice() * item.getQuantity();
            double discount = 0;

            if (item.getProductId().equals(details.getProductId())) {
                discount = itemTotal * details.getDiscount() / 100;
                totalDiscount += discount;
            }

            totalPrice += itemTotal;

            updatedItems.add(new UpdatedCartItemDTO(
                    item.getProductId(),
                    item.getQuantity(),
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
}



