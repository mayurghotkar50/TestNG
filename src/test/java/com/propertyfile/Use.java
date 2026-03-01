package com.propertyfile;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utility.BasicUtility;

public class Use {

	public static void main(String[] args) {

		try {
			
			FileInputStream file = new FileInputStream("./PropertiesFiles/config.properties");
			Properties p=new Properties();
			p.load(file);
			
			String browser=p.getProperty("bName");
			String url=p.getProperty("url");
			String username=p.getProperty("userName");
			String password=p.getProperty("password");
			
			BasicUtility b=new BasicUtility();
			WebDriver driver=b.openChrome(browser, url);
			
			b.visibilitySingleElement(driver,20, By.id("username"));
			driver.findElement(By.id("username")).sendKeys(username);
			
			b.visibilitySingleElement(driver,20, By.name("pwd"));
			driver.findElement(By.name("pwd")).sendKeys(password);
			
			b.visibilitySingleElement(driver,20, By.id("loginButton"));
			driver.findElement(By.id("loginButton")).click();



			
		} catch (Exception e) {
		}
	}

}
