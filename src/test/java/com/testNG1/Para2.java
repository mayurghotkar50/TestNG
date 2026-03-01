package com.testNG1;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.utility.BasicUtility;

public class Para2 {

	@Test 
	
	public void google() {
		BasicUtility bu=new BasicUtility();
		WebDriver driver=bu.openChrome("chrome","https://www.flipkart.com/" );
	}
	
	@Test
	
	public void facebook() {
		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://www.makemytrip.com/");
	}
	
	

}
