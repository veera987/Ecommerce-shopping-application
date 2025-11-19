package com.shopping.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shopping.dto.Customer;
import com.shopping.util.JdbcConnection;
public class CustomerDAO {
		private static final String insert="insert into customer_details(c_name, c_email_id, c_mobile_number, c_address, c_gender, c_password)values(?,?,?,?,?,?)";
		private static final String select_all_customer="select * from customer_details";
		private static final String customer_login = "select * from customer_details where (c_email_id=? or c_mobile_number=?) and c_password=?";
		public  boolean insertCustomerDetails(Customer c)
		{
			try {
				Connection connection=JdbcConnection.formysqlConnection();
				PreparedStatement preparedstatement=connection.prepareStatement(insert);
				preparedstatement.setString(1,c.getC_name());
				preparedstatement.setString(2,c.getC_email_id());
				preparedstatement.setLong(3,c. getC_mobile_number());
				preparedstatement.setString(4,c.getC_address());
				preparedstatement.setString(5,c.getC_gender());
				preparedstatement.setString(6,c.getC_password());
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
		public List<Customer> selectAllCustomerDetails()
		{
			//select * from customer_details//
			try {
				Connection connection=JdbcConnection.formysqlConnection();
				PreparedStatement preparedstatement=connection.prepareStatement(select_all_customer);
				ResultSet resultset=preparedstatement.executeQuery();
				List<Customer> listofcustomer=new ArrayList<Customer>();
				while(resultset.next())
				{
					Customer customerdetails=new Customer();
					customerdetails.setC_email_id(resultset.getString("c_email_id"));
					customerdetails.setC_mobile_number(resultset.getLong("c_mobile_number"));
					customerdetails.setC_password(resultset.getString("c_password"));
					listofcustomer.add(customerdetails);
				}
				return listofcustomer;
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return null;
		}
		
		public Customer selectCustomerDetailsByUsingEmailidorMobileNumberAndPassword(String emailidorMobileNumber,String password) {
//			
			try {
				Connection connection=JdbcConnection.formysqlConnection();
				PreparedStatement preparedstatement=connection.prepareStatement(customer_login);
				preparedstatement.setString(1,emailidorMobileNumber);
				preparedstatement.setString(2,emailidorMobileNumber);
				preparedstatement.setString(3, password);
				ResultSet resultset=preparedstatement.executeQuery();
				if(resultset.next()) {
					Customer customerdetails=new Customer();
					customerdetails.setC_id(resultset.getInt("c_id"));
					customerdetails.setC_email_id(resultset.getString("c_email_id"));
					customerdetails.setC_mobile_number(resultset.getLong("c_mobile_number"));
					customerdetails.setC_password(resultset.getString("c_password"));
					customerdetails.setC_name(resultset.getString("c_name"));
					customerdetails.setC_gender(resultset.getString("c_gender"));
					customerdetails.setC_address(resultset.getString("c_address"));
					return customerdetails;
				}
			} catch (ClassNotFoundException |SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			}
			return null;
			
			
		}

	}


