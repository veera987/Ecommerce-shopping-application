		package com.shopping.service;


	import java.util.List;
	import java.util.Scanner;

	import com.shopping.dao.CustomerDAO;
import com.shopping.dao.ProductDAO;
import com.shopping.dto.Cart;
import com.shopping.dto.Customer;
import com.shopping.dto.Payment;
import com.shopping.dto.Product;
import com.shopping.exception.CustomerDataInvalidException;

	public class CustomerService {
		CustomerDAO customerdao=new CustomerDAO();
		Customer customerdetails;
		ProductService productdetails=new 	ProductService();
		CartService cartservice =new CartService();
		PaymentService paymentservice=new PaymentService();
		Scanner sc=new Scanner(System.in);
		public void customerRegistration()
		{
			Customer customerdetail=new Customer();
			List<Customer>listofcustomers=customerdao.selectAllCustomerDetails();
			System.out.println("Enter the customer name");
			String cname=sc.next();
			System.out.println("Enter the customer EmailId");
			while(true)
			{
			String cemailid=sc.next();
			long emailidcount=listofcustomers.stream().filter((customer)->customer.getC_email_id().equals(cemailid)).count();
			if(emailidcount>0)
			{
				throw new CustomerDataInvalidException("EmailId already Existed");
			}
			try {
				if(!(cemailid.contains("@gmail.com")))
				{					
					throw new CustomerDataInvalidException("Inavild EmailId");
				}
				else {
					customerdetail.setC_email_id(cemailid);
					break;
				}
			}
				catch (CustomerDataInvalidException e) {
					System.out.println(e.getExceptionmsg());
					System.out.println("Re-enter customer emailid");
				}
			}
//			while(true) {
//			try {
//				if(!(cemailid.contains("@gmail.com")))
//				{
//					throw new CustomerDataInvalidException("Inavild EmailId");
//				}
//			}
//			catch (CustomerDataInvalidException e) {
//				System.out.println(e.getExceptionmsg());
//				cemailid=sc.next();
//				if(cemailid.contains("@gmail.com"))
//				{
//					break;
//				}
//			}
//			}
			System.out.println("Enter the customer mobile Number");
			while(true)
			{
			long cmobilenumber=sc.nextLong();
			long mobliecount=listofcustomers.stream().filter((customer)->customer.getC_mobile_number()==(cmobilenumber)).count();
			if(mobliecount>0)
			{
				throw new CustomerDataInvalidException("moblie number already existed");
			}
			try {
				if(!(cmobilenumber>=6000000000l&&cmobilenumber<=9999999999l))
				{
					throw new CustomerDataInvalidException("Invalid Moblie Number");
				}
				else {
					customerdetail.setC_mobile_number(cmobilenumber);
					break;
				}
				}		
				catch (CustomerDataInvalidException e)
				{
					System.out.println(e.getExceptionmsg());
					System.out.println("Re-Enter customer mobile number");
				}
			}
//			while(true)
//			{
//				try {
//				if(!(cmobilenumber>=6000000000l&&cmobilenumber<=9999999999l))
//				{
//					throw new CustomerDataInvalidException("Invalid Moblie Number");
//				}
//				}
//				catch (CustomerDataInvalidException e)
//				{
//					System.out.println(e.getExceptionmsg());
//					cmobilenumber=sc.nextLong();
//					if(cmobilenumber>=6000000000l&&cmobilenumber<=9999999999l)
//					{
//						break;
//					}
//				}
//			}

			System.out.println("Enter the customer Address");
			String cAddress=sc.next();
			System.out.println("Enter the customer Gender");
			String cgender=sc.next();
			System.out.println("Enter the password");
			
			String cpassword=sc.next();
			long passwordcount=listofcustomers.stream().filter((customer)->customer.getC_password().equals(cpassword)).count();
			if(passwordcount>0)
			{
				throw new CustomerDataInvalidException("password already existed");
			}
			customerdetail.setC_name(cname);
			customerdetail.setC_address(cAddress);
			customerdetail.setC_gender(cgender);
			customerdetail.setC_password(cpassword);
			if(customerdao.insertCustomerDetails(customerdetail))
			{
				System.out.println(cname +"Registration Sucessfull.........");
			}
			else {
				System.out.println("server 500");
			}
		}
		ProductDAO productdao=new ProductDAO();
		public void customer_login() {
			System.out.println("Enter customer email id or mobile number..");
			String emailidorMobilenumber=sc.next();
			System.out.println("Enter the customer password..");
			String c_password=sc.next();
			Customer customerdetails=customerdao.selectCustomerDetailsByUsingEmailidorMobileNumberAndPassword(emailidorMobilenumber,c_password);
				if(customerdetails!=null) {
				System.out.println("Login successfull....");
				if(customerdetails.getC_gender().equalsIgnoreCase("male")) {
					System.out.println("Heloo Mr's :"+customerdetails.getC_name());
				}
				if(customerdetails.getC_gender().equalsIgnoreCase("female")) {
					System.out.println("Heloo Miss :"+customerdetails.getC_name());
				}
				System.out.println("Enter \n 1.For All Product Details \n 2.For Cart Details \n 3.For Order Details");
				switch(sc.nextInt()) {
				case 1:
					System.out.println("All the Product Details");
					List<Product>allproductdetails=productdao.selectallproductsdetails();
					int num=1;
					//System.out.println(listOfProduct);
					for(Product productdetails:allproductdetails) {
						System.out.println("S.No: "+num++);
						System.out.println("Product Name: "+productdetails.getP_name());
						System.out.println("Product Brand: "+productdetails.getP_brand());
						System.out.println("Product Price: "+productdetails.getP_price());
						System.out.println("Product Category: "+productdetails.getP_category());
						System.out.println("Product MF Date: "+productdetails.getP_manufacture_date());
						System.out.println("Product EXDate: "+productdetails.getP_expiredate());
						System.out.println("Product Discount: "+productdetails.getP_discount());
						System.out.println("---------------------------------------------");
					}
					System.out.println("Select S.No to add to cart or to buy..");
					int sno=sc.nextInt();
					Product productdetails=allproductdetails.get(sno-1);
					System.out.println(productdetails);
					System.out.println("Select \n 1.o For add to cart \n 2. For To Buy");
					switch(sc.nextInt()) {
					case 1:
						System.out.println("Add product to cart");
						System.out.println("Enter the Product Quantity");
						int quantity=sc.nextInt();
						Cart cartdetails=new Cart();
						cartdetails.setC_id(customerdetails.getC_id());
						cartdetails.setP_id(productdetails.getP_id());
						cartdetails.setP_quantity(quantity);
						cartservice.addcartdetails(cartdetails);
					break;
					
					case 2:System.out.println("To Buy");
					System.out.println("Enter the Product Quantity");
					int productquantity=sc.nextInt();
					double discount=((((productdetails.getP_price())*(productdetails.getP_discount()/100)))* productquantity);
					System.out.println("Product Name: "+productdetails.getP_name());
					System.out.println("Product Brand: "+productdetails.getP_brand());
					System.out.println("Product Price: "+productdetails.getP_price());
					System.out.println("Product Category: "+productdetails.getP_category());
					System.out.println("Product Discount: "+discount);
					double amount=(productdetails.getP_price()-discount);
					System.out.println("Product Amount to be paid:"+amount);
					Payment paymentdetails=new Payment();
					Product productdetailsProduct=new Product();
					paymentservice.paymentProcessDetails(productdetails.getP_id(),customerdetails.getC_id(),amount,customerdetails.getC_address(),productdetails.getQuantity());
					
					break;
					default:
						System.out.println("Invalid option");
						break;
					}
					break;
					
				
				case 2:
					System.out.println("Enter the cart details");
					break;
					
				case 3:
					System.out.println("Enter the order details");
					break;
				default:
					System.out.println("Invalid option..");
					break;
				}
			}
			else {
				System.out.println("Invalid emailid or mobile number and password..");
			}
			{
				
			}
			
		}
	}


	


