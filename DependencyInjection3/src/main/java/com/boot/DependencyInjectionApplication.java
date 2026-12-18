package com.boot;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
public class DependencyInjectionApplication {
	public static void main(String[] args) {
		ApplicationContext context = null;
		context = SpringApplication.run(DependencyInjectionApplication.class, args);
		Developer dev = context.getBean(Developer.class);
		dev.startCoding();
	}

}
