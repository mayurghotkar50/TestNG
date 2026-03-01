package com.action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class Action3 {

	public static void main(String[] args) {

		BasicUtility bu=new BasicUtility();
		
		WebDriver driver=bu.openChrome("chrome", "https://demoqa.com/automation-practice-form");
		
		bu.scrollByDown(driver, 1);

		Actions ac = new Actions(driver);
		
		
		WebElement ele=driver.findElement(By.id("firstName"));
		
		//.build().perform() for multiple option
		ac.click(ele);
		ac.sendKeys("mayur");
		ac.build().perform();
		
		
	}
}
