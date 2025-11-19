package com.shopping.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class Orders implements Serializable {
//	o_id, c_id, p_id, p_quantity, o_address, o_date
	private int o_id;
	private int c_id;
	private int p_id;
	private int p_quantity;
	private String o_address;
	private LocalDate o_date;
	
	public Orders(int p_quantity, String o_address, LocalDate o_date) {
		super();
		this.p_quantity = p_quantity;
		this.o_address = o_address;
		this.o_date = o_date;
	}
	
	public Orders() {
		
	}

	public int getP_quantity() {
		return p_quantity;
	}

	public void setP_quantity(int p_quantity) {
		this.p_quantity = p_quantity;
	}

	public String getO_address() {
		return o_address;
	}

	public void setO_address(String o_address) {
		this.o_address = o_address;
	}

	public LocalDate getO_date() {
		return o_date;
	}

	public void setO_date(LocalDate o_date) {
		this.o_date = o_date;
	}

	public int getO_id() {
		return o_id;
	}

	public int getC_id() {
		return c_id;
	}

	public int getP_id() {
		return p_id;
	}

	@Override
	public String toString() {
		return "Orders id:" + getO_id()+
				"\nCustomer id:" + getC_id() +
				"\nProduct id:" + getP_id() + 
				"\nProduct quantity:" + getP_quantity()
				+ "\nOrder address:" + getO_address()+ 
				"\nOrder date:" + getO_date();
	}

	public void setO_id(int o_id) {
		this.o_id = o_id;
	}

	public void setC_id(int c_id) {
		this.c_id = c_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}
	
	

	
	
	
}
