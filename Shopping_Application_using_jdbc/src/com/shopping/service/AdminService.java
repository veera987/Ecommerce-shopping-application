package com.shopping.service;


import java.util.List;
import java.util.Scanner;

import com.shopping.dao.AdminDAO;
import com.shopping.dto.Admin;
import com.shopping.dto.Customer;
import com.shopping.exception.AdminDataInvalidException;
import com.shopping.exception.CustomerDataInvalidException;

public class AdminService {
AdminDAO admindao=new AdminDAO();
List<Admin>listofadmin=admindao.selectalladmindetails();
Scanner sc=new Scanner(System.in);
public void adminRegistration() {
	Admin admindetails=new Admin();
	System.out.println("Enter the admin emailid..");
	while(true) {
		String aemailid=sc.next();
		long emailidcount=listofadmin.stream().filter((admin)->admin.getA_email_id().equals(aemailid)).count();
		if(emailidcount>0)
		{
			throw new AdminDataInvalidException("EmailId already Existed");
		}
		try {
			if(!(aemailid.contains("@gmail.com")))
			{					
				throw new AdminDataInvalidException("Inavild EmailId");
			}
			else {
				admindetails.setA_email_id(aemailid);
				break;
			}
		}
			catch (AdminDataInvalidException e) {
				System.out.println(e.getExceptionmsg());
				System.out.println("Re-enter admin emailid");
			}
		
	}
	System.out.println("Enter the password");
	
	String apassword=sc.next();
	long passwordcount=listofadmin.stream().filter((admin)->admin.getA_password().equals(apassword)).count();
	if(passwordcount>0)
	{
		throw new CustomerDataInvalidException("password already existed");
	}
	System.out.println("Enter the admin role...");
	String adminrole=sc.next();
	admindetails.setA_password(apassword);
	admindetails.setA_role(adminrole);
	if(admindao.insertadmindetails(admindetails))
	{
		System.out.println("Registration Sucessfull.........");
	}
	else {
		System.out.println("server 500");
	}
}
	ProductService productservice=new ProductService();
	public void adminLogin() {
		System.out.println("Enter the admin email id");
		String adminemailid=sc.next();
		System.out.println("Enter the admin password..");
		String adminpassword=sc.next();
		Admin admindetails=admindao.selectAdminDetailsByUsingEmailidAndPassword(adminemailid,adminpassword);
		if(admindetails!=null) {
		System.out.println("Enter \n 1.To insert Product Details \n 2.To insert Product based on Brand");
		switch(sc.nextInt()) {
		case 1:
			System.out.println("Insert product details...");
			productservice.pdetails();
			break;
		case 2:
			System.out.println("Insert products by using brand...");
			productservice.productdetailsforbrand();
			break;
		default:
			System.out.println("Invalid Request");
			break;
			
	}
	
}
		else {
			System.out.println("Invalid emailid  and password..");
		}


	}
}
