package com.shopping.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment implements Serializable {
//	payment_id, c_id, p_id, payment_type, payment_status, amount, payment_date
	private  int payment_id;
	private int c_id;
	private int p_id;
	private String payment_type;
	private String payment_status;
	private double amount;
	private LocalDate payment_date;
	
	public Payment() {
		
	}
	public Payment( String payment_type, String payment_status, double amount, LocalDate payment_date) {
		super();
		this.payment_type = payment_type;
		this.payment_status = payment_status;
		this.amount = amount;
		this.payment_date = payment_date;
	}
	public void setC_id(int c_id) {
		this.c_id=c_id;
	}
	public int getC_id() {
		return c_id;
	}
	public String getPayment_type() {
		return payment_type;
	}
	public void setPayment_type(String payment_type) {
		this.payment_type = payment_type;
	}
	public String getPayment_status() {
		return payment_status;
	}
	public void setPayment_status(String payment_status) {
		this.payment_status = payment_status;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amounttopurchase) {
		this.amount = amounttopurchase;
	}
	public LocalDate getPayment_date() {
		return payment_date;
	}
	public void setPayment_date(LocalDate payment_date) {
		this.payment_date = payment_date;
	}
	public int getPayment_id() {
		return payment_id;
	}
	public int getP_id() {
		return p_id;
	}
	@Override
	public String toString() {
		return "Payment id:" + getPayment_id()+
				"\n Customer id:" + getC_id() +
				"\n Product id:" + getP_id() +
				" \n Payment_type:"+getPayment_type() + 
				"\n Payment status:" + getPayment_status() +
				"\n Amount:" + getAmount() + 
				"\n Payment date:"+ getPayment_date();
	}
	public void setP_id(int p_id) {
		this.p_id = p_id;
	}
	
	
}
