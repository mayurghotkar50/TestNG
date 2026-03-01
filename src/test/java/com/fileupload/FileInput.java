package com.fileupload;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.utility.BasicUtility;

public class FileInput {

	public static void main(String[] args) {

		BasicUtility bu = new BasicUtility();

		WebDriver driver = bu.openChrome("chrome", "https://practice-automation.com/file-upload/");

		WebElement ele = driver.findElement(By.id("file-upload"));

		try {
			//for sendkeys it not work because FileInput Stream only read data not upload file and same for AutoIt application
			//FileInputStream file = new FileInputStream("./Files/Mayur.txt");
			String s=System.getProperty("user.dir")+"\\Files\\Mayur.txt";
			ele.sendKeys(s);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
