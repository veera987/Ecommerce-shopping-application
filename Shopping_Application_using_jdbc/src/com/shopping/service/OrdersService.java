package com.shopping.service;

import java.util.Scanner;

import com.shopping.dao.OrderDAO;
import com.shopping.dto.Customer;
import com.shopping.dto.Orders;
import com.shopping.dto.Payment;
import com.shopping.dto.Product;

public class OrdersService {
	OrderDAO orderdao=new OrderDAO();
public void getorderdetails(Payment p,String address,int quantity) {
	Scanner sc=new Scanner(System.in);
	Orders orderdetails=new Orders();
	orderdetails.setC_id(p.getC_id());
	orderdetails.setP_id(p.getP_id());
	orderdetails.setO_address(address);
	orderdetails.setO_date(p.getPayment_date());
	orderdetails.setP_quantity(quantity);
	if(	orderdao.insertallthepaymentsdetailsintoordertable(orderdetails)) {
		System.out.println("Order Placed Successfully..");
	}
	else {
		System.out.println("Sever 500");
	}  
	System.out.println("Select Address to deliver the Product \n"+"1."+address+"\n2.Change Address");
	
	switch(sc.nextInt()) {
	case 1:
		orderdetails.setO_address(address);
		break;
	case 2:
		System.out.println("Enter New Address");
		address=sc.next();
		break;
	default:
		System.out.println("Invalid option");
		break;
	}
	System.out.println(orderdetails);
	
	
}
}
