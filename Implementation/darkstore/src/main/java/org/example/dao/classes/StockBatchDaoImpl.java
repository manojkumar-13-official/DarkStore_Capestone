package org.example.dao.classes;

import org.example.dao.interfaces.StockBatchDao;
import org.example.entity.StockBatch;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StockBatchDaoImpl implements StockBatchDao {

    @Override
    public StockBatch getStockBatchById(int stockBatchId) {
        StockBatch stockBatch = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from stockbatch where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, stockBatchId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                stockBatch = new StockBatch(
                        rs.getInt("id"),
                        rs.getInt("productid"),
                        rs.getInt("darkstoreid"),
                        rs.getString("batchnumber"),
                        rs.getInt("quantityavailable"),
                        rs.getDate("expirydate").toLocalDate()
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return stockBatch;
    }

    @Override
    public List<StockBatch> getAllStockBatch() {
        List<StockBatch> stockBatches = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from stockbatch";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                StockBatch stockBatch = new StockBatch(
                        rs.getInt("id"),
                        rs.getInt("productid"),
                        rs.getInt("darkstoreid"),
                        rs.getString("batchnumber"),
                        rs.getInt("quantityavailable"),
                        rs.getDate("expirydate").toLocalDate()
                );

                stockBatches.add(stockBatch);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return stockBatches;
    }

    @Override
    public String addStockBatch(StockBatch stockBatchData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into stockbatch (productid, darkstoreid, batchnumber, quantityavailable, expirydate) values (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, stockBatchData.getProductId());
            ps.setInt(2, stockBatchData.getDarkStoreId());
            ps.setString(3, stockBatchData.getBatchNumber());
            ps.setInt(4, stockBatchData.getQuantityAvailable());
            ps.setDate(5, Date.valueOf(stockBatchData.getExpiryDate()));

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Stock Batch Added Successfully" : "Stock Batch Not Added";
    }

    @Override
    public StockBatch updateStockBatch(StockBatch stockBatchData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update stockbatch set productid = ?, darkstoreid = ?, batchnumber = ?, quantityavailable = ?, expirydate = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, stockBatchData.getProductId());
            ps.setInt(2, stockBatchData.getDarkStoreId());
            ps.setString(3, stockBatchData.getBatchNumber());
            ps.setInt(4, stockBatchData.getQuantityAvailable());
            ps.setDate(5, Date.valueOf(stockBatchData.getExpiryDate()));
            ps.setInt(6, stockBatchData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return stockBatchData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteStockBatch(int stockBatchId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from stockbatch where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, stockBatchId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Stock Batch Deleted Successfully" : "Stock Batch Not Found";
    }
}