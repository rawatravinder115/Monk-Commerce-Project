package monk.commerce.project.strategy;

import monk.commerce.project.enums.CouponType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class CouponStrategyFactory {

    private final Map<CouponType, CouponStrategy> strategyMap;

    public CouponStrategyFactory(List<CouponStrategy> strategies) {
        strategyMap = new HashMap<>();
        strategies.forEach(s -> {
            if (s instanceof CartWiseCouponStrategy)
                strategyMap.put(CouponType.CART_WISE, s);
            else if (s instanceof ProductWiseCouponStrategy)
                strategyMap.put(CouponType.PRODUCT_WISE, s);
            else if (s instanceof BxGyCouponStrategy)
                strategyMap.put(CouponType.BXGY, s);
        });
    }

    public CouponStrategy getStrategy(CouponType type) {
        return strategyMap.get(type);
    }
}
