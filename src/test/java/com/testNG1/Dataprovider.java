package com.testNG1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utility.BasicUtility;

public class Dataprovider {

	@DataProvider
	public Object[][] logindata(){
	Object[][] ar=new Object[4][2];
	
	ar[0][0]=("rakeshphalke94@gmail.com");
	ar[0][1]=("Moto2@123");
	
	ar[1][0]=("rakeshphalke94@gmail.com");
	ar[1][1]=("Moto");
	
	ar[2][0]=("rakeshphalke@gmail.com");
	ar[2][1]=("Moto2@123");
	
	ar[3][0]=("rakeshphalk@gmail.com");
	ar[3][1]=("Moto2@1");
	

	return ar;
					
	}
	
	@Test(dataProvider = "logindata")
	
	public void logintest(String uName,String pwd) {
		BasicUtility bu=new BasicUtility();
		WebDriver driver=bu.openChrome("chrome","https://online.actitime.com/mghotkar/login.do");
		
		bu.visibilitySingleElement(driver, 20,By.id("username") );
		driver.findElement(By.id("username")).sendKeys(uName);
		
		bu.visibilitySingleElement(driver, 20, By.name("pwd"));
		driver.findElement(By.name("pwd")).sendKeys(pwd);
		
		driver.findElement(By.cssSelector("a#loginButton")).click();
		
	}
	
	
}
