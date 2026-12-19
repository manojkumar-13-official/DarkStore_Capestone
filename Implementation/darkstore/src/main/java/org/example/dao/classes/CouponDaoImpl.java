package org.example.dao.classes;

import org.example.dao.interfaces.CouponDao;
import org.example.entity.Coupon;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CouponDaoImpl implements CouponDao {

    @Override
    public Coupon getCouponById(int couponId) {
        Coupon coupon = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from coupon where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, couponId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("code"),
                        rs.getDate("validity").toLocalDate(),
                        rs.getDouble("discount"),
                        rs.getString("discounttype"),
                        rs.getDouble("minamount")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return coupon;
    }

    @Override
    public List<Coupon> getAllCoupons() {
        List<Coupon> coupons = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from coupon";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Coupon coupon = new Coupon(
                        rs.getInt("id"),
                        rs.getString("code"),
                        rs.getDate("validity").toLocalDate(),
                        rs.getDouble("discount"),
                        rs.getString("discounttype"),
                        rs.getDouble("minamount")
                );

                coupons.add(coupon);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return coupons;
    }

    @Override
    public String addCoupon(Coupon couponData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into coupon (code, validity, discount, discounttype, minamount) values (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, couponData.getCode());
            ps.setDate(2, Date.valueOf(couponData.getValidity()));
            ps.setDouble(3, couponData.getDiscount());
            ps.setString(4, couponData.getDiscountType());
            ps.setDouble(5, couponData.getMinAmount());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Coupon Added Successfully" : "Coupon Not Added";
    }

    @Override
    public Coupon updateCoupon(Coupon couponData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update coupon set code = ?, validity = ?, discount = ?, discounttype = ?, minamount = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, couponData.getCode());
            ps.setDate(2, Date.valueOf(couponData.getValidity()));
            ps.setDouble(3, couponData.getDiscount());
            ps.setString(4, couponData.getDiscountType());
            ps.setDouble(5, couponData.getMinAmount());
            ps.setInt(6, couponData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return couponData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteCoupon(int couponId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from coupon where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, couponId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Coupon Deleted Successfully" : "Coupon Not Found";
    }
}