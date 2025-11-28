package com.prodapt.XML;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Lab1 {
	public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext("prodapt1.xml");
        System.out.println("spring ioc container is ready");
		Hello h=(Hello) ctx.getBean("hello");
		System.out.println(h);
		System.out.println("labmyconfig1 done");
	}

}
