package com.selenium_nov;

import java.io.BufferedReader;
import java.nio.file.attribute.BasicFileAttributes;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.utility.BasicUtility;

public class Alert3 {

	public static void main(String[] args) {

		BasicUtility bu = new BasicUtility();
		WebDriver driver= bu.Launch("chrome","https://demoqa.com/alerts");
		
		bu.scrollByUp(driver, 2);
		WebElement altbtn = driver.findElement(By.id("confirmButton"));
		altbtn.click();
		
		Alert alt=driver.switchTo().alert();
		alt.getText();
		alt.accept();

	}

}
