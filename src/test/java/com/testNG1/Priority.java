package com.testNG1;

import org.testng.annotations.Test;

public class Priority {

	@Test(priority = 1)
	public void login() {
		System.out.println("first");
	}
	
	@Test(priority = 3)
	public void logout() {
		System.out.println("third");
	}
	@Test(priority = 2)
	public void cart() {
		System.out.println("second");
	}
}
