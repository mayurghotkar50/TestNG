package com.action;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.BasicUtility;

//active element 
public class ActiveElemt {

	public static void main(String[] args) {

		BasicUtility bu=new BasicUtility(); 
		WebDriver driver=bu.Launch("chrome","https://online.actitime.com/mghotkar/login.do");
		
		driver.switchTo().activeElement().sendKeys("rakeshphalke94@gmail.com");
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		driver.switchTo().activeElement().sendKeys("Moto@123");
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		driver.switchTo().activeElement().sendKeys(Keys.TAB);
		driver.switchTo().activeElement().sendKeys(Keys.ENTER);

		
		
		
		
	}

}
