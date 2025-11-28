package com.withoutframework;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmpLab {
	public static void main(String[] args) {
		System.out.println("spring ioc is ready");
//		Employee e=(Employee) ctx.getBean("empbean");
//		Employee e2=(Employee) ctx.getBean("empbean2");
EmployeConfig conf= new EmployeConfig();
Employee e1=conf.Econfig();
Employee e2=conf.Econfig();
		System.out.println(e1);
		
		System.out.println(e2);

		if((e1.hashCode())==(e2.hashCode())) {
			System.out.println("singleton");
		}else {
			System.out.println("prototype");
		}
		System.out.println(" emp lab done");
	}

}
