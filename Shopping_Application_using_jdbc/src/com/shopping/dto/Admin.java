package com.shopping.dto;

import java.io.Serializable;

public class Admin implements Serializable{


//a_id, a_email_id, a_password, a_role
	private int a_id;
	private String a_email_id;
	private String a_password;
	private String a_role;
	
	public Admin(){
		
	}
	public Admin(String a_email_id, String a_password, String a_role) {
		super();
		this.a_email_id = a_email_id;
		this.a_password = a_password;
		this.a_role = a_role;
	}
	public int getA_id() {
		return a_id;
	}
	public String getA_email_id() {
		return a_email_id;
	}
	public void setA_email_id(String a_email_id) {
		this.a_email_id = a_email_id;
	}
	public String getA_password() {
		return a_password;
	}
	public void setA_password(String a_password) {
		this.a_password = a_password;
	}
	public String getA_role() {
		return a_role;
	}
	public void setA_role(String a_role) {
		this.a_role = a_role;
	}
	@Override
	public String toString() {
		return "Admin id:"+getA_id()
				+ "Admin email_id:"+getA_email_id()+
			"\n Admin password:"+getA_password()+
			"\n Admin role:"+getA_role();
	}
	
	
}
