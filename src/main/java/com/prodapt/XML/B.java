package com.prodapt.XML;

public class B {
	private int b;
	private String msg;
	
	
	public B(String msg) {
		super();
		this.msg = msg;
	}
	public B() {
		super();
	}
	public B(int b, String msg) {
		super();
		this.b = b;
		this.msg = msg;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	@Override
	public String toString() {
		return "B [b=" + b + ", msg=" + msg + "]";
	}
	

}
