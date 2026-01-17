package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DiscountResult {
    private double discountAmount;
    private CartDTO updatedCart;
}

