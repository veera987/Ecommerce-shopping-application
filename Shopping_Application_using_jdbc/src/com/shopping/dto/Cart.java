package com.shopping.dto;

import java.io.Serializable;

public class Cart implements Serializable{


//	cart_id, p_id, c_id, p_quantity
	
	private int cart_id;
	private int p_id;
	private int c_id;
	private int p_quantity;
	public Cart() {
		
	}
	public Cart( int p_quantity) {
		super();
		this.p_quantity = p_quantity;
	}


	public int getP_quantity() {
		return p_quantity;
	}


	public void setP_quantity(int p_quantity) {
		this.p_quantity = p_quantity;
	}


	public int getCart_id() {
		return cart_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}
	public int getP_id() {
		return p_id;
	}
	public void setC_id(int c_id) {
		this.c_id = c_id;
	}
	public int getC_id() {
		return c_id;
	}
	@Override
	public String toString() {
		return "Cart_id:"+getCart_id()+
				 "Product_id:"+getP_id()+
				 "Customer id:"+getC_id()+
				 "Product quantity:"+getP_quantity();
				
	}
	
	
	
	

}
