package org.example.dao.classes;

import org.example.dao.interfaces.ProductDao;
import org.example.entity.Product;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao {

    @Override
    public Product getProductById(int productId) {
        Product product = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from product where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("category"),
                        rs.getString("unit")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from product";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("category"),
                        rs.getString("unit")
                );

                products.add(product);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return products;
    }

    @Override
    public String addProduct(Product productData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into product (name, price, category, unit) values (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, productData.getName());
            ps.setDouble(2, productData.getPrice());
            ps.setString(3, productData.getCategory());
            ps.setString(4, productData.getUnit());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Product Added Successfully" : "Product Not Added";
    }

    @Override
    public Product updateProduct(Product productData) {
        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "update product set name = ?, price = ?, category = ?, unit = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, productData.getName());
            ps.setDouble(2, productData.getPrice());
            ps.setString(3, productData.getCategory());
            ps.setString(4, productData.getUnit());
            ps.setInt(5, productData.getId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return productData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteProduct(int productId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from product where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, productId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Product Deleted Successfully" : "Product Not Found";
    }
}