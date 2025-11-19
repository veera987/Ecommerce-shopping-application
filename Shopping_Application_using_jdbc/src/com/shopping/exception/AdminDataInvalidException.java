package com.shopping.exception;

public class AdminDataInvalidException extends RuntimeException{
	private String exceptionmsg;
	public AdminDataInvalidException(){
		super();
		
	}
	public AdminDataInvalidException(String exceptionmsg){
		super();
	this.exceptionmsg=exceptionmsg;
	}
	public String getExceptionmsg() {
		return exceptionmsg;
	}
	public void setExceptionmsg(String exceptionmsg) {
		this.exceptionmsg = exceptionmsg;
	}
	@Override
	public String toString()
	{
		return getClass() + " : "+getExceptionmsg();
	}
}
