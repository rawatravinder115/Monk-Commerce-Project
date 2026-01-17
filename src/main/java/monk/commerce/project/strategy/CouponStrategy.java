package monk.commerce.project.strategy;

import monk.commerce.project.dto.CartDTO;
import monk.commerce.project.dto.UpdatedCartResponseDTO;
import monk.commerce.project.entity.Coupon;

public interface CouponStrategy {

    boolean isApplicable(Coupon coupon, CartDTO cart);

    UpdatedCartResponseDTO applyDiscount(Coupon coupon, CartDTO cart);
}

