package com.ndagani.dao;

import com.ndagani.config.DBConnection;
import com.ndagani.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    //READ ALL PRODUCTS
    public List <Product> getAllProducts(){
        List<Product> products=new ArrayList<>();

        String sql="SELECT * FROM products";

        try(
            Connection conn=DBConnection.getConnection();
            PreparedStatement stmt=conn.prepareStatement(sql);
            ResultSet rs=stmt.executeQuery()){

            
            while(rs.next()){
                Product product=new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getBigDecimal("unit_price"),
                    rs.getInt("stock"),
                    rs.getInt("reorder_level")
                );
                products.add(product);
                        }
            }catch(SQLException e){
                e.printStackTrace();
            }
        return products;
    }




//Add product
public boolean addProduct(Product product){

    String sql="INSERT INTO products(name,category,unit_price,stock,reorder_level)"
    + "VALUES (?,?,?,?,?)";

     try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, product.getName());
        stmt.setString(2, product.getCategory());
        stmt.setBigDecimal(3, product.getUnitPrice());
        stmt.setInt(4, product.getStock());
        stmt.setInt(5, product.getReorderLevel());

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

// GET PRODUCT BY ID
public Product getProductById(int productId) {

    String sql = "SELECT * FROM products WHERE product_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, productId);

        try (ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {

                return new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getBigDecimal("unit_price"),
                    rs.getInt("stock"),
                    rs.getInt("reorder_level")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
// UPDATE PRODUCT
public boolean updateProduct(Product product) {

    String sql = "UPDATE products SET name = ?, category = ?, unit_price = ?, "
               + "stock = ?, reorder_level = ? WHERE product_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, product.getName());
        stmt.setString(2, product.getCategory());
        stmt.setBigDecimal(3, product.getUnitPrice());
        stmt.setInt(4, product.getStock());
        stmt.setInt(5, product.getReorderLevel());
        stmt.setInt(6, product.getProductId());

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

}

// DELETE PRODUCT
public boolean deleteProduct(int productId) {

    String sql = "DELETE FROM products WHERE product_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, productId);

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

// SEARCH PRODUCTS BY NAME
public List<Product> searchProducts(String keyword) throws SQLException {

    List<Product> products = new ArrayList<>();

    String sql = "SELECT * FROM products WHERE name LIKE ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, "%" + keyword + "%");

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getBigDecimal("unit_price"),
                    rs.getInt("stock"),
                    rs.getInt("reorder_level")
                );

                products.add(product);
            }
        }
    }

    return products;
}
// REDUCE PRODUCT STOCK WITH SHARED CONNECTION
public void reduceStock(Connection conn, int productId, int quantity)
        throws SQLException {

    String sql = "UPDATE products " +
            "SET stock = stock - ? " +
            "WHERE product_id = ? AND stock >= ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, quantity);
        stmt.setInt(2, productId);
        stmt.setInt(3, quantity);

        int rowsUpdated = stmt.executeUpdate();

        if (rowsUpdated == 0) {
            throw new SQLException(
                "Insufficient stock or product does not exist. Product ID: "
                + productId
            );
        }
    }
}
// UPDATE PRODUCT PRICE FROM HEAD OFFICE
public boolean updateProductPrice(int productId, java.math.BigDecimal newPrice) {

    String sql = "UPDATE products SET unit_price = ? WHERE product_id = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setBigDecimal(1, newPrice);
        stmt.setInt(2, productId);

        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}