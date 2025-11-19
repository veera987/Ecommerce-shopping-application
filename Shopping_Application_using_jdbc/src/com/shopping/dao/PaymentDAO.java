package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.Payment;
import com.shopping.util.JdbcConnection;

public class PaymentDAO {
private static final String insert="insert into payment_details(c_id, p_id, payment_type, payment_status, amount, payment_date) values(?,?,?,?,?,?)";
public boolean insertallthepaymentdetails(Payment p) {
	try {
		Connection connection=JdbcConnection.formysqlConnection();
		PreparedStatement preparedstatement=connection.prepareStatement(insert);
		preparedstatement.setInt(1, p.getC_id());
		preparedstatement.setInt(2, p.getP_id());
		preparedstatement.setString(3,p.getPayment_type());
		preparedstatement.setString(4, p.getPayment_status());
		preparedstatement.setDouble(5, p.getAmount());
		preparedstatement.setDate(6, Date.valueOf(p.getPayment_date()));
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
