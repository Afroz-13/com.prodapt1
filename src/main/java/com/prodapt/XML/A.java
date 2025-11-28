package com.prodapt.XML;

public class A {
	private int a;
	private String msg;
	public A() {
		super();
		System.out.println("A class default constructor");
	}
	
	public A(int a, String msg) {
		super();
		this.a = a;
		this.msg = msg;
		System.out.println("A class Arg constructor");
	}

	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "A [a=" + a + ", msg=" + msg + "]";
	}
	
	

}
