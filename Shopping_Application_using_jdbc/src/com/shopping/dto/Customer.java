package com.shopping.dto;

import java.io.Serializable;

public class Customer implements Serializable {


	//c_id, c_name, c_email_id, c_mobile_number, c_address, c_gender, c_password
	private int c_id;
	private String c_name;
	private String c_email_id;
	private Long c_mobile_number;
	private String c_address;
	private String c_gender ;
	private String c_password;
	
	
	public Customer() {
		
	}
	public Customer(String c_name, String c_email_id, Long c_mobile_number, String c_address, String c_gender,
			String c_password) {
		super();
		this.c_name = c_name;
		this.c_email_id = c_email_id;
		this.c_mobile_number = c_mobile_number;
		this.c_address = c_address;
		this.c_gender = c_gender;
		this.c_password = c_password;
	}
	public void setC_id(int c_id) {
		this.c_id=c_id;
	}
	public int getC_id() {
		return c_id;
	}
	public String getC_name() {
		return c_name;
	}
	public void setC_name(String c_name) {
		this.c_name = c_name;
	}
	public String getC_email_id() {
		return c_email_id;
	}
	public void setC_email_id(String c_email_id) {
		this.c_email_id = c_email_id;
	}
	public Long getC_mobile_number() {
		return c_mobile_number;
	}
	public void setC_mobile_number(Long c_mobile_number) {
		this.c_mobile_number = c_mobile_number;
	}
	public String getC_address() {
		return c_address;
	}
	public void setC_address(String c_address) {
		this.c_address = c_address;
	}
	public String getC_password() {
		return c_password;
	}
	public void setC_password(String c_password) {
		this.c_password = c_password;
	}
	public String getC_gender() {
		return c_gender;
	}
	public void setC_gender(String c_gender) {
		this.c_gender=c_gender;
	}
	@Override
	public String toString() {
		return "Customer id:"+getC_id()
				+ "Customer name:"+getC_name()+
				"\n Customer email_id:"+getC_email_id()+
				"\n Customer mobile number:"+getC_mobile_number()+
				"\n Customer address:"+getC_address()+
				"\n Customer gender:"+getC_gender()+
				"\n Customer password:"+getC_password();
				
	}
	
	
	


}
