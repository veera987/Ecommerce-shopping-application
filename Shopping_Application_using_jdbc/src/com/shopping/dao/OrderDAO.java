package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.Orders;
import com.shopping.util.JdbcConnection;


public class OrderDAO {
private static final String insert="insert into order_details(c_id, p_id, p_quantity, o_address, o_date) values(?,?,?,?,?)";
public boolean insertallthepaymentsdetailsintoordertable(Orders o) {
	try {
		Connection connection=JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatement=connection.prepareStatement(insert);
		preparedstatement.setInt(1,o.getC_id());
		preparedstatement.setInt(2, o.getP_id());
		preparedstatement.setInt(3, o.getP_quantity());
		preparedstatement.setString(4,o.getO_address());
		preparedstatement.setDate(5,Date.valueOf(o.getO_date()));
		int result=preparedstatement.executeUpdate();
		if(result!=0) {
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
}
