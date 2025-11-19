package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.shopping.dao.OrderDAO;
import com.shopping.dao.PaymentDAO;
import com.shopping.dto.Customer;
import com.shopping.dto.Orders;
import com.shopping.dto.Payment;
import com.shopping.dto.Product;

public class PaymentService {
Scanner sc=new Scanner(System.in);
PaymentDAO paymentdao=new PaymentDAO();
public void paymentProcessDetails(int p_id,int c_id,double amount,String address,int quantity) {
	OrdersService orderservice=new OrdersService();
	
	Payment paymentdetails=new Payment();
	paymentdetails.setC_id(c_id);
	paymentdetails.setPayment_date(LocalDate.now());
	System.out.println("Enter \n 1.For UPI \n 2.Cash on Delivery \n 3.Debit Card \n 4.Net payment \n 5.EMI" );
	switch(sc.nextInt()) {
	case 1:
		paymentdetails.setPayment_type("UPI");
		paymentdetails.setPayment_status("Payment Sucess");
		break;
	case 2:
		paymentdetails.setPayment_type("Cash on Delivery");
		paymentdetails.setPayment_status("Under Processing");
		break;
	
	case 3:
		paymentdetails.setPayment_type("DebitCard");
		paymentdetails.setPayment_status("Payment Sucess");
		break;
	case 4:
		paymentdetails.setPayment_type("NetBanking");
		paymentdetails.setPayment_status("Payment Sucess");
		break;
	case 5:
		paymentdetails.setPayment_type("EMI");
		paymentdetails.setPayment_status("Under Processing");
		break;
		default:
			System.out.println("Invalid choice...");
	}
	System.out.println("Enter the Amount");
	double amounttopurchase=sc.nextDouble();
	if(amounttopurchase==amount) {
		paymentdetails.setC_id(c_id);
		paymentdetails.setPayment_date(LocalDate.now());
		paymentdetails.setP_id(p_id);
		
		paymentdetails.setAmount(amounttopurchase);
		System.out.println(paymentdetails);
		 paymentdao.insertallthepaymentdetails(paymentdetails);
		 orderservice.getorderdetails(paymentdetails,address,quantity);
	}
	else {
		System.out.println("Invalid Amount...");
	}
	
}
}
