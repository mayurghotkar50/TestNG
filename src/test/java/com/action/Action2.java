package com.action;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class Action2 {

	public static void main(String[] args) {
		
		BasicUtility bu = new BasicUtility();
		WebDriver driver=bu.Launch("chrome","https://demoqa.com/selectable");
		
		bu.scrollByDown(driver, 2);
		Actions ac= new Actions(driver);

		WebElement f1=driver.findElement(By.xpath("//*[@id=\"verticalListContainer\"]/li[1]"));
		//use perform for single action
		ac.click(f1).perform();
		ac.moveToElement(f1).perform();
		driver.quit();
		
		

	}

}
