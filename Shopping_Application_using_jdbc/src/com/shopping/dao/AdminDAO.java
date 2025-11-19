package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shopping.dto.Admin;
import com.shopping.util.JdbcConnection;

public class AdminDAO {
	private static final String insert="insert into admin_details(a_email_id, a_password, a_role) values(?,?,?)";
	private static final String select="select * from admin_details";
	private static final String admin_login = "select * from admin_details where a_email_id=?  and a_password=?";
	public boolean insertadmindetails(Admin a) {
		try {
			Connection connection=JdbcConnection.formysqlConnection();
			PreparedStatement preparedstatement=connection.prepareStatement(insert);
			preparedstatement.setString(1,a.getA_email_id());
			preparedstatement.setString(2, a.getA_password());
			preparedstatement.setString(3, a.getA_role());
			int result=preparedstatement.executeUpdate();
			if(result!=0)
			{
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
	public List<Admin> selectalladmindetails(){
		Connection connection;
		try {
			connection = JdbcConnection.formysqlConnection();
			PreparedStatement preparedstatement=connection.prepareStatement(select);
			ResultSet resultset=preparedstatement.executeQuery();
			List<Admin> listofadmin=new ArrayList<Admin>();
			while(resultset.next())
			{
				Admin admindetails=new Admin();
				admindetails.setA_email_id(resultset.getString("a_email_id"));
				admindetails.setA_password(resultset.getString("a_password"));
				admindetails.setA_role(resultset.getString("a_role"));
				listofadmin.add(admindetails);
			}
			return listofadmin;
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
		
	}
	public Admin selectAdminDetailsByUsingEmailidAndPassword(String emailid,String password) {
//		
		try {
			Connection connection=JdbcConnection.formysqlConnection();
			PreparedStatement preparedstatement=connection.prepareStatement(admin_login);
			preparedstatement.setString(1,emailid);
			preparedstatement.setString(2, password);
			ResultSet resultset=preparedstatement.executeQuery();
			if(resultset.next()) {
				Admin admindetails=new Admin();
				admindetails.setA_email_id(resultset.getString("a_email_id"));
				admindetails.setA_password(resultset.getString("a_password"));
				return admindetails;
			}
		} catch (ClassNotFoundException |SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		return null;
		
		
	}

}
