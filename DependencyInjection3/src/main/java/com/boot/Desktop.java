package com.boot;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Component
public class Desktop implements Computer {
	@Override
	public void code() {
		System.out.println("Coding in Desktop.................");
	}

}
