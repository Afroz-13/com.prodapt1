package com.prodapt1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Lab1 {

	public static void main(String[] args) {
		ApplicationContext ctx= new AnnotationConfigApplicationContext(MyConfig.class);
		System.out.println("spring IOC container is ready");
	A a1=(A) ctx.getBean("newbean");
	A a2= (A) ctx.getBean("newbean");
	System.out.println(a1);
	System.out.println(a2);
	B b1= (B) ctx.getBean("newbean2");
	B b2= (B) ctx.getBean("newbean2");
Hello h=(Hello) ctx.getBean("hello");
	System.out.println(b1);
	System.out.println(b2);
System.out.println(h);
	if(a1==a2&&b2==b1) {
		System.out.println("singleton");
	}else {
		System.out.println("not singleton");
	}
		System.out.println("lab1 done ");
	}
}
