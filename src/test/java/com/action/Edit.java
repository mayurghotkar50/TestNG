package com.action;

import java.nio.file.attribute.BasicFileAttributes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class Edit {

	public static void main(String[] args) {

		BasicUtility bu=new BasicUtility();
		WebDriver driver=bu.openChrome("chrome","https://demoqa.com/webtables");
		
		bu.scrollByDown(driver, 1);
		
		bu.visibilitySingleElement(driver, 20,By.id("edit-record-1") );
		WebElement ele=driver.findElement(By.id("edit-record-1"));
		ele.click();
		
		Actions ac=new Actions(driver); 
		bu.visibilitySingleElement(driver, 20,By.id("firstName"));
		WebElement input=driver.findElement(By.id("firstName"));
		input.clear();
		
		ac.sendKeys(input,"mayur").build().perform();
		WebElement submit=driver.findElement(By.id("submit"));
		ac.click(submit).perform();
		
	}

}
