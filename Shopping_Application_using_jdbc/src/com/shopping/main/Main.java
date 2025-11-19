package com.shopping.main;

import java.util.Scanner;

import com.shopping.service.AdminService;
import com.shopping.service.CustomerService;

public class Main {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		CustomerService c=new CustomerService();
		AdminService a=new AdminService();
		
		boolean status=true;
//		String s="****----****Welcome To a14_Shopping****----****";
//		for(int i=0;i<s.length();i++)
//		{
//			try {
//				Thread.sleep(200);
//				System.out.print(s.charAt(i));
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
		while(true)
		{
			System.out.println("Enter"
					+"\n 1.for Admin Login"
					+"\n 2.For Customer Regsitration"
					+"\n 3.For Customer Login"
					+"\n 4.For Admin Registration");
			switch (scanner.nextInt()) {
			case 1:
				System.out.println("Admin Login");
				a.adminLogin();
				break;
			case 2:
			{
				System.out.println("customer Registration");
				c.customerRegistration();
			}
				break;
			case 3:
				System.out.println("customer Login");
				c.customer_login();
				break;
				
			case 4:
				System.out.println("Admin registration");
				a.adminRegistration();
				break;
			default:
				System.out.println("Invalid Request");
				break;
			}
				System.out.println("Do You want To Continue Enter");
				System.out.println("yes"+"\nNo");
				String str1=scanner.next();
				if(str1.equalsIgnoreCase("No"));
		{
					status=false;
					System.out.println("Thank you Visit Again....");
				}
		}
		
	}

}
