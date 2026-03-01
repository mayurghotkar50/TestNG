package com.testNG1;

import org.testng.annotations.Test;

public class dependency {

	@Test
	public void login() {
		System.out.println("login succssful");
	}
	
	@Test(dependsOnMethods = "login")
	public void checkout() {
		System.out.println("second test");
	}
}
