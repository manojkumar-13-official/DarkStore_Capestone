package org.example.service;

import org.example.dao.interfaces.CouponDao;
import org.example.entity.Coupon;

import java.util.List;

public class CouponService {

    public CouponDao couponDao;

    public CouponService(CouponDao couponDao){
        this.couponDao = couponDao;
    }

    public Coupon getCouponById(int couponId){
        return couponDao.getCouponById(couponId);
    }

    public List<Coupon> getAllCoupons(){
        return couponDao.getAllCoupons();
    }

    public String addCoupon(Coupon couponData){
        return couponDao.addCoupon(couponData);
    }

    public Coupon updateCoupon(Coupon couponData){
        return couponDao.updateCoupon(couponData);
    }

    public String deleteCoupon(int couponId){
        return couponDao.deleteCoupon(couponId);
    }
}
