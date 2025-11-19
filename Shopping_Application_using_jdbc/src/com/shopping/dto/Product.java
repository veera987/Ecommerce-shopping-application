package com.shopping.dto;

import java.io.Serializable;
import java.sql.Date;

public class Product implements Serializable {

//	p_id, p_name, p_brand, p_price, p_manufacture_date, p_experidate, p_quantity, p_category, p_discount
	
	private int p_id;
	private String p_name;
	private String p_brand;
	private double p_price;
	private Date p_manufacture_date;
	private Date p_expiredate;
	private int quantity;
	private String p_categoty;
	private double p_discount;
	
	public Product() {
		
	}
	public Product(String p_name, String p_brand, double p_price, Date p_manufacture_date, Date p_expiredate,
			int quantity, String p_categoty, double p_discount) {
		super();
		this.p_name = p_name;
		this.p_brand = p_brand;
		this.p_price = p_price;
		this.p_manufacture_date = p_manufacture_date;
		this.p_expiredate = p_expiredate;
		this.quantity = quantity;
		this.p_categoty = p_categoty;
		this.p_discount = p_discount;
	}
	public int getP_id() {
		return p_id;
	}
	public void setP_id(int p_id) {
	this.p_id=p_id;
		
	}
	public String getP_name() {
		return p_name;
	}

	public void setP_name(String p_name) {
		this.p_name = p_name;
	}

	public String getP_brand() {
		return p_brand;
	}

	public void setP_brand(String p_brand) {
		this.p_brand = p_brand;
	}

	public double getP_price() {
		return p_price;
	}

	public void setP_price(double p_price) {
		this.p_price = p_price;
	}

	public Date getP_manufacture_date() {
		return p_manufacture_date;
	}

	public void setP_manufacture_date(Date p_manufacture_date) {
		this.p_manufacture_date = p_manufacture_date;
	}

	public Date getP_expiredate() {
		return p_expiredate;
	}

	public void setP_expiredate(Date p_expiredate) {
		this.p_expiredate = p_expiredate;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getP_category() {
		return p_categoty;
	}

	public void setP_categoty(String p_categoty) {
		this.p_categoty = p_categoty;
	}

	public double getP_discount() {
		return p_discount;
	}

	public void setP_discount(double p_discount) {
		this.p_discount = p_discount;
	}

	@Override
	public String toString() {
		return "Product_id:"+getP_id()
				+ "\n Product name: " + getP_name() +
				"\n Product brand:" + getP_brand() +
				"\n Product price:" + getP_price() +
				"\n Product manufacture_date:"+getP_manufacture_date ()+
				"\n Product expiredate:" + getP_expiredate()+
				"\n Product quantity:" + getQuantity() +
				"\n Prduct categoty:"+getP_category()+
				
				 "\n Product discount:" + getP_discount()+"\n --------------------\n";
	}
	
}
