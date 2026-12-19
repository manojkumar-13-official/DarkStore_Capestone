package org.example.dao.classes;

import org.example.dao.interfaces.DarkStoreDao;
import org.example.entity.DarkStore;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DarkStoreDaoImpl implements DarkStoreDao {

    @Override
    public DarkStore getDarkStoreById(int darkStoreId) {
        DarkStore darkStore = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from darkstore where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, darkStoreId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                darkStore = new DarkStore(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("pincode"),
                        rs.getString("phone"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return darkStore;
    }

    @Override
    public List<DarkStore> getAllDarkStore() {
        List<DarkStore> darkStores = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from darkstore";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DarkStore darkStore = new DarkStore(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("pincode"),
                        rs.getString("phone"),
                        rs.getString("status")
                );

                darkStores.add(darkStore);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return darkStores;
    }

    @Override
    public String addDarkStore(DarkStore darkStoreData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into darkstore (name, address, pincode, phone, status) values (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, darkStoreData.getName());
            ps.setString(2, darkStoreData.getAddress());
            ps.setString(3, darkStoreData.getPincode());
            ps.setString(4, darkStoreData.getPhone());
            ps.setString(5, darkStoreData.getStatus());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Dark Store Added Successfully" : "Dark Store Not Added";
    }

    @Override
    public DarkStore updateDarkStore(DarkStore darkStoreData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update darkstore set name = ?, address = ?, pincode = ?, phone = ?, status = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, darkStoreData.getName());
            ps.setString(2, darkStoreData.getAddress());
            ps.setString(3, darkStoreData.getPincode());
            ps.setString(4, darkStoreData.getPhone());
            ps.setString(5, darkStoreData.getStatus());
            ps.setInt(6, darkStoreData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return darkStoreData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteDarkStore(int darkStoreId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from darkstore where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, darkStoreId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Dark Store Deleted Successfully" : "Dark Store Not Found";
    }
}