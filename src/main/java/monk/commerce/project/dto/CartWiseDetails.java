package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartWiseDetails {
    private double threshold;     // minimum cart total
    private double discount;      // percentage discount
}

