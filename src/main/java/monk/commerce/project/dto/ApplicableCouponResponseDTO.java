package monk.commerce.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import monk.commerce.project.enums.CouponType;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ApplicableCouponResponseDTO {
    private UUID couponId;
    private CouponType type;
    private double discount;
}

