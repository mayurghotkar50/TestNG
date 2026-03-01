package com.fileupload;

import java.io.File;
import java.lang.annotation.ElementType;
import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.utility.BasicUtility;

public class AutomateNow {

	public static void main(String[] args) {

		// Create BasicUtility object
		BasicUtility bu = new BasicUtility();

		// launch browser
		WebDriver driver = bu.openChrome("chrome", "https://practice-automation.com/file-upload/");

		// Scroll down page
		
		bu.scrollByDown(driver, 1);

		// use Explicit Wait
		bu.visibilitySingleElement(driver, 20, By.id("file-upload"));

		// Find upload button
		WebElement upload = driver.findElement(By.id("file-upload"));

		// elm.click();//it click directly using sendKeys

		// To get file provide path
		String f = System.getProperty("user.dir") + "\\Files\\Mayur.txt";

		// sendkeys upload file
		
		upload.sendKeys(f);


	}

}
