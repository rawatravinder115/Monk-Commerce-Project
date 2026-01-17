📌Coupons Management API – Spring Boot

This project implements a RESTful Coupons Management System for an e-commerce platform using Spring Boot.

It supports multiple discount strategies and follows the Strategy Pattern to keep business rules isolated and extensible.

🛠️ Tech Stack

Java 17

Spring Boot 3

Spring Web

Spring Data JPA

Lombok

🚀 API Endpoints

(Refer to Swagger UI for detailed request/response models)

✅ Implemented Coupon Cases
1. Cart-Wise Coupons

Business Rule:
Apply % discount on entire cart if minimum cart value is satisfied.

Handled Edge Cases:

Cart total exactly equals threshold.

Floating-point rounding issues.

Empty cart.

Inactive / expired coupon.

Coupon usage limit exceeded.

Large cart with many items.

2. Product-Wise Coupons

Business Rule:
Apply % discount only to a specific product.

Handled Edge Cases:

Product appears multiple times with different quantities.

Target product not present in cart.

Zero or negative quantity prevention.

Price updates handled at runtime.

Coupon not applied to other products.

3. BxGy (Buy X Get Y) Coupons

Business Rule:
Buy certain quantity of selected products and get some products free.

Handled Edge Cases (IMPORTANT):

Partial quantity does NOT qualify.

Repetition limit enforcement.

Cheapest eligible free product selection.

Multiple buy products combined to satisfy quantity.

Multiple get products with different prices.

Avoids giving more free items than cart quantity.

Prevents negative price after discount.

Handles both single-product and multi-product BxGy rules.

⚙️ System-Level Validations

Coupon expiration validation.

Active / inactive coupon status.

Coupon max usage & used count tracking.

One-coupon-per-cart enforcement.

Null / invalid request validation.

Accurate per-item and total discount calculation.

Prevents discount greater than cart value.

❌ Unimplemented / Considered Cases
Case	Reason
Coupon stacking	Requires complex rule conflict resolution
Category-based coupons	Product-category mapping not implemented
User-specific coupons	Authentication context not present
Priority-based coupon resolution	Needs rule engine
Distributed usage limits	Requires Redis/locking
Inventory-aware coupons	Needs product service
Dynamic pricing during checkout	Out of scope
📌 Assumptions

Only one coupon per cart.

Prices are immutable during calculation.

Free items are monetary discounts, not physical items.

Taxes & shipping excluded.

Coupon input structure is valid.

No concurrency requirements.

⚠️ Limitations

No user authentication.

No concurrent usage protection.

No coupon stacking.

Simplified product & cart domain model.

🧩 Extensibility

Add new coupon type by:

Extend CouponType

Implement CouponStrategy

Register in CouponStrategyFactory
