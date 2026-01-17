package monk.commerce.project.dto;

import lombok.Data;
import monk.commerce.project.enums.CouponType;

import java.time.LocalDate;

@Data
public class CouponRequestDTO {
    private CouponType type;
    private String detailsJson;
    private LocalDate expiryDate;
}

