package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class ExAtion {

	public static void main(String[] args) {

		BasicUtility bu= new BasicUtility();
		WebDriver driver=bu.openChrome("chrome","https://demoqa.com/droppable");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		bu.scrollByDown(driver,1);
		
		
		WebElement src=driver.findElement(By.id("draggable"));
		WebElement des=driver.findElement(By.id("droppable"));
		
		Actions ac=new Actions(driver);
		//ac.dragAndDrop(src, des).perform();  //for single action use .perform()
		
		ac.moveToElement(src).clickAndHold().moveToElement(des).release().build().perform();
		//for multiple action we use .build().perform()
	}

}
