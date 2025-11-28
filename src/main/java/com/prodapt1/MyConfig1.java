package com.prodapt1;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
@Configuration
@Import({MyConfig.class})
public class MyConfig1 {

	@Bean(name="newbean3")
	@Lazy(false)//prototype always lazy
	@Scope("prototype")
	public B createB1() {
		return new B(34,"welcome to spring  from B class method creatB1");
	}
	@Bean(name="newbean2")
	@Lazy(false)//prototype always lazy
	@Scope("prototype")
	public B createB() {
		return new B(31,"welcome to spring from B class from method createB");
	}
	
	@Bean(name="hello")
	@Scope("prototype")
	public Hello createHello(A a,@Qualifier("newbean3")B b) {
		return new Hello(a,b);
		
	}

}
