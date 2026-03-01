package com.selenium_nov;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert1 {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		
		
		WebElement ele = driver.findElement(By.tagName("body"));
		for(int i=0;i<2;i++) {
			ele.sendKeys(Keys.PAGE_DOWN);
		}
		
		WebElement altbtn = driver.findElement(By.id("alertButton"));
		altbtn.click();
		
		Alert alt=driver.switchTo().alert();
		alt.getText();
		alt.accept();
		
		
		
	}

}
