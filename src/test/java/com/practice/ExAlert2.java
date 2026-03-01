package com.practice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.selenium_nov.Alert1;
import com.utility.BasicUtility;

public class ExAlert2 {

	public static void main(String[] args) {

		BasicUtility b= new BasicUtility();
		WebDriver driver = b.openChrome("chrome", "https://demoqa.com/alerts");
		
		driver.findElement(By.id("promtButton")).click();
		Alert a = driver.switchTo().alert();
		a.sendKeys("mayur");
		a.accept();
		
	
		
	}

}
