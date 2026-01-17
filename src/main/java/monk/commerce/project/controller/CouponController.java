package monk.commerce.project.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import monk.commerce.project.dto.ApplicableCouponResponseDTO;
import monk.commerce.project.dto.CartDTO;
import monk.commerce.project.dto.CouponRequestDTO;
import monk.commerce.project.dto.UpdatedCartResponseDTO;
import monk.commerce.project.entity.Coupon;
import monk.commerce.project.service.CouponApplicationService;
import monk.commerce.project.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Coupons API", description = "APIs for Coupon Management & Application")
@RestController
@RequestMapping("/coupons")
@RequiredArgsConstructor
public class CouponController {

    @Autowired
    private final CouponService couponService;

    @Autowired
    private final CouponApplicationService applicationService;


    @GetMapping("/getall-coupon")
    public List<Coupon> getAll() {
        return couponService.findAll();
    }

    @GetMapping("/{id}")
    public Coupon getById(@PathVariable UUID id) {
        return couponService.findById(id);
    }

    @PostMapping("/applicable-coupons")
    public List<ApplicableCouponResponseDTO> applicableCoupons(@RequestBody CartDTO cart) {
        return applicationService.findApplicableCoupons(cart);
    }

    @PostMapping("/apply-coupon/{id}")
    public UpdatedCartResponseDTO applyCoupon(@PathVariable UUID id,
                                              @RequestBody CartDTO cart) {
        return applicationService.applyCoupon(id, cart);
    }

    @PostMapping("/create-coupon")
    public Coupon create(@RequestBody CouponRequestDTO dto) {
        return couponService.create(dto);
    }

    @PutMapping("/{id}")
    public Coupon update(@PathVariable UUID id, @RequestBody CouponRequestDTO dto) {
        return couponService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        couponService.delete(id);
    }
}

