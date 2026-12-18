package org.example.dao.classes;

import org.example.dao.interfaces.RiderDao;
import org.example.entity.Rider;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RiderDaoImpl implements RiderDao {

    @Override
    public Rider getRiderById(int riderId) {
        Rider rider = null;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from rider where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, riderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                rider = new Rider(rs.getInt("id"),rs.getInt("darkstoreId"), rs.getString("firstname"), rs.getString("lastname"),rs.getString("phone"),rs.getString("status"), rs.getString("vehicleType"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return rider;
    }

    @Override
    public List<Rider> getAllRiders() {
        List<Rider> riders = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from rider";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Rider rider = new Rider(rs.getInt("id"),rs.getInt("darkstoreId"), rs.getString("firstName"), rs.getString("lastName"),rs.getString("phone"), rs.getString("vehicleType"), rs.getString("status"));

                riders.add(rider);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return riders;
    }

    @Override
    public String addRider(Rider riderData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "insert into rider(darkstoreId,firstName, lastName,phone, vehicleType, status) values (?, ?, ?, ?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,riderData.getDarkStoreId());
            ps.setString(2, riderData.getFirstname());
            ps.setString(3, riderData.getLastname());
            ps.setString(4,riderData.getPhone());
            ps.setString(5, riderData.getVehicleType());
            ps.setString(6, riderData.getStatus());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Rider Added Successfully" : "Rider Not Added";
    }

    @Override
    public Rider updateRider(Rider riderData) {

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "update rider set firstName = ?, lastName = ?, vehicleType = ?, status = ?,phone = ?, darkstoreId = ? where id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, riderData.getFirstname());
            ps.setString(2, riderData.getLastname());
            ps.setString(3, riderData.getVehicleType());
            ps.setString(4, riderData.getStatus());
            ps.setString(5,riderData.getPhone());
            ps.setInt(6,riderData.getDarkStoreId());
            ps.setInt(7, riderData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return riderData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteRider(int riderId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "delete from rider where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, riderId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Rider Deleted Successfully" : "Rider Not Found";
    }

}
