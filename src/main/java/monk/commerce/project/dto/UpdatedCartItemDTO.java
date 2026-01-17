package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatedCartItemDTO {
    private Long productId;
    private int quantity;
    private double price;
    private double totalDiscount;
}

