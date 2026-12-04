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
                    rs.getInt("Product_id"),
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

}
