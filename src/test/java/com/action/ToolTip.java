package com.action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utility.BasicUtility;

public class ToolTip {

	public static void main(String[] args) {

		BasicUtility bu=new BasicUtility();
		WebDriver driver = bu.Launch("chrome","https://demoqa.com/tool-tips");
		
		//WebDriverWait wt=new WebDriverWait(driver, Duration.ofSeconds(20));
		//wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("toolTipButton")));
		
		WebElement elemt=driver.findElement(By.id("toolTipButton"));
		
		Actions ac=new Actions(driver);
		ac.moveToElement(elemt).perform();
		
		//for hover use inspect element in event listner delete document or window then try
		//ot ctrl+shift+c it stuck for few second 
		
		String hover=driver.findElement(By.cssSelector(".tooltip-inner")).getText();
	
		System.out.println(hover);
		
	}

}
