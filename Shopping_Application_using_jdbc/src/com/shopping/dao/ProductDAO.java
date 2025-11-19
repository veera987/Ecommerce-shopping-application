package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shopping.dto.Customer;
import com.shopping.dto.Product;
import com.shopping.util.JdbcConnection;

public class ProductDAO {
	private static final String  insert="insert into product_details ( p_name, p_brand, p_price, p_manufacture_date, p_experidate, p_quantity, p_category, p_discount) values (?,?,?,?,?,?,?,?)";
	private static final String select="select * from product_details";
	public boolean insertproductdetails(Product p) {
	try {
		Connection connection=JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatement=connection.prepareStatement(insert);
		preparedstatement.setString(1,p.getP_name());
		preparedstatement.setString(2, p.getP_brand());
		preparedstatement.setDouble(3, p.getP_price());
		preparedstatement.setDate(4,p.getP_manufacture_date());
		preparedstatement.setDate(5, p.getP_expiredate());
		preparedstatement.setInt(6,p.getQuantity());
		preparedstatement.setString(7,p.getP_category());
		preparedstatement.setDouble(8,p.getP_discount());
		int result=preparedstatement.executeUpdate();
		if(result!=0)
		{
			return true;
		}
		else {
			return false;
		}
	}
	catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

public boolean insertmorethanproduct(List<Product> listofproductdetails) {
	try {
		Connection connection=JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatement=connection.prepareStatement(insert);
		for(Product productDetails:listofproductdetails) {
			preparedstatement.setString(1, productDetails.getP_name());
			preparedstatement.setString(2, productDetails.getP_brand());
			preparedstatement.setDouble(3, productDetails.getP_price());
			preparedstatement.setDate(4,productDetails.getP_manufacture_date());
			preparedstatement.setDate(5, productDetails.getP_expiredate());
			preparedstatement.setInt(6,productDetails.getQuantity());
			preparedstatement.setString(7,productDetails.getP_category());
			preparedstatement.setDouble(8,productDetails.getP_discount());
		}
		preparedstatement.addBatch();
		int[] results=preparedstatement.executeBatch();
		if(results.length!=0) {
			return true;
		}
		else {
			return false;
		}
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

public List<Product> selectallproductsdetails(){
	Connection connection;
	try {
		connection = JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatement=connection.prepareStatement(select);
		ResultSet resultset=preparedstatement.executeQuery();
		List<Product> listofproducts=new ArrayList<Product>();
		while(resultset.next()) {
			Product productdetails=new Product();
			productdetails.setP_id(resultset.getInt("p_id"));
			productdetails.setP_name(resultset.getString("p_name"));
			productdetails.setP_brand(resultset.getString("p_brand"));
			productdetails.setP_categoty(resultset.getString("p_category"));
			productdetails.setP_manufacture_date(resultset.getDate("p_manufacture_date"));
			productdetails.setP_expiredate(resultset.getDate("p_experidate"));
			productdetails.setP_price(resultset.getDouble("p_price"));
			productdetails.setP_discount(resultset.getDouble("p_discount"));
			productdetails.setQuantity(resultset.getInt("p_quantity"));
			listofproducts.add(productdetails);
		}
		return listofproducts;
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return null;
	
	
}



}

