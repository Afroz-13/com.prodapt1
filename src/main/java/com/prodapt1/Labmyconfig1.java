package com.prodapt1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Labmyconfig1 {
	public static void main(String[] args) {
		ApplicationContext ctx= new AnnotationConfigApplicationContext(MyConfig1.class);
		System.out.println("spring ioc container is ready");
		Hello h=(Hello) ctx.getBean("hello");
		System.out.println(h);
		System.out.println("labmyconfig1 done");
	}

}
