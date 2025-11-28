package com.prodapt1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration
public class MyConfig {
	
	@Bean(name="newbean")
	@Lazy(value = false)
	public A createA() {
		return new A(21,"welcome to spring");
	}
}
