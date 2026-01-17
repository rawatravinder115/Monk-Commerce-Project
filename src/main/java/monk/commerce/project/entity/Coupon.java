package monk.commerce.project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import monk.commerce.project.enums.CouponType;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@Table(name = "coupons")
@AllArgsConstructor
@NoArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue
    private UUID id;

    @Enumerated(EnumType.STRING)
    private CouponType type;

    @Column(columnDefinition = "TEXT")
    private String detailsJson;

    private LocalDate expiryDate;
    private boolean active = true;

    // ---- NEW FIELDS ----
    private int maxUsage = 100;
    private int usedCount = 0;
}


