package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BxGyDetails {

    private List<ProductQuantity> buyProducts;
    private List<ProductQuantity> getProducts;

    private int repetitionLimit;
}

