package com.shopping.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.shopping.dao.ProductDAO;
import com.shopping.dto.Product;

public class ProductService {
ProductDAO productdao=new ProductDAO();
 
Scanner sc=new Scanner(System.in);
//p_name, p_brand, p_price, p_manufacture_date, p_experidate, p_quantity, p_category, p_discount
public void pdetails() {
	System.out.println("Enter the product name..");
	String productname=sc.next();
	System.out.println("Enter the product brand");
	String productbrand=sc.next();
	System.out.println("Enter the product price");
	int productprice=sc.nextInt();
	System.out.println("Enter the product manufacture date");
	String manufacturedate=sc.next();
	System.out.println("Enter the product expiredate");
	String expiredate=sc.next();
	System.out.println("Enter the product quantity");
	int productquantity=sc.nextInt();
	System.out.println("Enter the product category");
	String productcategory=sc.next();
	System.out.println("Enter the product discount");
	double productdiscount=sc.nextDouble();
	Product productdetails=new Product();
	productdetails.setP_name(productname);
	productdetails.setP_brand(productbrand);
	productdetails.setP_price(productprice);
	productdetails.setP_manufacture_date(Date.valueOf(manufacturedate));
	productdetails.setP_expiredate(Date.valueOf(expiredate));
	productdetails.setQuantity(productquantity);
	productdetails.setP_categoty(productcategory);
	productdetails.setP_discount(productdiscount);
	
	productdao.insertproductdetails(productdetails);
	
}
public void productdetailsforbrand() {
	List<Product> list=new ArrayList<Product>();
	System.out.println("Enter the Product Brand");
	String probrand=sc.next();
	System.out.println("Number of Products under "+probrand+" Brand");
	int noOfProducts=sc.nextInt();
	String nu[]= {"First","Second","Third","Fourth","Fifth"};
	int num=1;
	for(int i=0;i<=num;i++) {
	System.out.println("Enter the "+nu[i]+" st Product Details");
	System.out.println("Enter the Product Name");
	String proname=sc.next();
	System.out.println("Enter the product price");
	int productprice=sc.nextInt();
	System.out.println("Enter the product M.f. date");
	String mfd=sc.next();
	System.out.println("Enter the product E.X Date");
	String epd=sc.next();
	System.out.println("Enter the product Discount");
	double prodiscount=sc.nextDouble();
	System.out.println("Enter the product category");
	String procategory=sc.next();
	System.out.println("Enter the product quantity");
	int proquantity=sc.nextInt();
	Product productdetails=new Product();
//	productdetails.setP_id();
	productdetails.setP_name(proname);
	productdetails.setP_brand(probrand);
	productdetails.setP_price(productprice);
	productdetails.setP_manufacture_date(Date.valueOf(mfd));
	productdetails.setP_expiredate(Date.valueOf(epd));
	productdetails.setP_discount(prodiscount);
	productdetails.setP_categoty(procategory);
	productdetails.setQuantity( proquantity);
	list.add(productdetails);
	}
	if(productdao.insertmorethanproduct(list)) {
		System.out.println("Product inserted successfully...");
	}
	else {
		System.out.println("Service error 500..");
	}
	
	
}
public List<Product> allproductdetails() {
	return productdao.selectallproductsdetails();
}



}
