package com.testNG1;

import org.testng.annotations.Test;

public class Grouping {

	
	@Test(groups="smoke")
	public void logintest() {
		System.out.println("smoke test login");
	}
	@Test(groups="regression")
	public void loginWithInvalid() {
		System.out.println("regression with invalid credential");
	}
	
	@Test(groups="smoke")
	public void logout() {
		System.out.println("smoke logout");
	}
	
}
