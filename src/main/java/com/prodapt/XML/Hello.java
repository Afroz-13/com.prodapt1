package com.prodapt.XML;

public class Hello {
	private A a;
	private B b;
	
	
//	private static Hello hlo;
//	static Hello create(A a,B b) {
//		if(hlo==null) {
//			hlo=new Hello(a,b);
//		}
//		return hlo;
//	}
	public Hello(A a, B b) {
		super();
		this.a = a;
		this.b = b;
	}
	private Hello() {
		super();
	}
	public A getA() {
		return a;
	}
	public void setA(A a) {
		this.a = a;
	}
	public B getB() {
		return b;
	}
	public void setB(B b) {
		this.b = b;
	}
	@Override
	public String toString() {
		return "Hello [a=" + a + ", b=" + b + "]";
	}
	

}
