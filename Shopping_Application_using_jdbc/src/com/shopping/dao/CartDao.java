package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.Cart;
import com.shopping.util.JdbcConnection;



public class CartDao {
private static final String insert="insert into cart_details (p_id, c_id, p_quantity) values(?,?,?)";
public boolean insertCartDetails(Cart cartDetails) {
	try {
		Connection connection=JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatment=connection.prepareStatement(insert);
		preparedstatment.setInt(1, cartDetails.getC_id());
		preparedstatment.setInt(2, cartDetails.getP_id());
		preparedstatment.setInt(3,cartDetails.getP_quantity());
		int result=preparedstatment.executeUpdate();
		if(result!=0)
		{
			return true;
		}
		else {
			return false;
		}
	} catch (ClassNotFoundException | SQLException e) {
		e.printStackTrace();
	}
	return false;
}
}
