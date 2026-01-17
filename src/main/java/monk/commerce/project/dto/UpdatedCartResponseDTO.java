package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdatedCartResponseDTO {
    private List<UpdatedCartItemDTO> items;
    private double totalPrice;
    private double totalDiscount;
    private double finalPrice;
}

