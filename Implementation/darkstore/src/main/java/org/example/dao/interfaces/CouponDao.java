package org.example.dao.interfaces;

import org.example.entity.Coupon;

import java.util.List;

public interface CouponDao {
    Coupon getCouponById(int couponId);

    List<Coupon> getAllCoupons();

    String addCoupon(Coupon couponData);

    Coupon updateCoupon(Coupon couponData);

    String deleteCoupon(int couponId);
}
