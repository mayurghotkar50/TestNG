package com.practice;

import java.io.BufferedReader;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.selenium_nov.Alert1;
import com.utility.BasicUtility;

public class ExAlert {

	public static void main(String[] args) {

		BasicUtility bu = new BasicUtility();
		WebDriver driver = bu.openChrome("chrome", "https://demoqa.com/alerts");
		System.out.println("start");

		WebElement we = driver.findElement(By.id("alertButton"));
		we.click();

		Alert alt = driver.switchTo().alert();

		String s = alt.getText();
		System.out.println(s);

		alt.accept();

	}

}
