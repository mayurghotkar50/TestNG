package com.testNG1;

import java.io.FileInputStream;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import com.utility.BasicUtility;

public class WithSuite {

	WebDriver driver;
	BasicUtility bu=new BasicUtility();
	Properties p=new Properties();

	@BeforeSuite
	public void init()  {
		try {
			FileInputStream file = new FileInputStream("./PropertiesFiles/config.properties");
			p.load(file);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@AfterSuite
	public void teardown() {
		p.clear();
	}
	@BeforeMethod
	public void lauch() {
		driver=bu.openChrome("chrome","https://online.actitime.com/mghotkar/login.do");
		System.out.println("before method : lauch chrome and open actitime");
	}
	@Test(priority = 1)	
	public void visibleUname() {
		bu.visibilitySingleElement(driver, 20,By.id("username") );
		driver.findElement(By.id("username")).isDisplayed();
		System.out.println("username display");
	}
	
	@Test(priority = 2)
	public void visiblePassword() {
		bu.visibilitySingleElement(driver, 20, By.name("pwd"));
		driver.findElement(By.name("pwd")).isDisplayed();
		System.out.println("password display");
	}
	@Test(priority = 3)
	public void login() {
		
		bu.visibilitySingleElement(driver, 20,By.id("username") );
		driver.findElement(By.id("username")).sendKeys(p.getProperty("userName"));
		
		bu.visibilitySingleElement(driver, 20, By.name("pwd"));
		driver.findElement(By.name("pwd")).sendKeys(p.getProperty("userName"));

		bu.visibilitySingleElement(driver, 20,By.id("loginButton"));
		driver.findElement(By.id("loginButton")).click();
		System.out.println("login successful");
	}
	@AfterMethod
	public void close() {
		driver.close();
		System.out.println("after method :driver close ");
	}

	
	
	
}
