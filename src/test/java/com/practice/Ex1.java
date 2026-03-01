package com.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utility.BasicUtility;

public class Ex1 {

	public static void main(String[] args) {
/*
		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/mghotkar/login.do");
		*/
		//same code basic utility method
		BasicUtility bu=new BasicUtility();
		WebDriver driver2=bu.openChrome("chrome","https://online.actitime.com/mghotkar/login.do");
		
		driver2.findElement(By.id("username")).sendKeys("rakeshphalke94@gmail.com");
		driver2.findElement(By.name("pwd")).sendKeys("Moto@123");
		driver2.findElement(By.id("loginButton")).click();
		
		WebDriverWait wt=new WebDriverWait(driver2,Duration.ofSeconds(20));
		wt.until(ExpectedConditions.visibilityOfAllElementsLocatedBy
				(By.xpath("//*[@id=\"topNavigation\"]/div[1]/div[1]/div/div[7]/div[1]/button/div")));
	
			
		List<WebElement> list=driver2.findElements
		(By.xpath("//*[@id=\"topNavigation\"]/div[1]/div[1]/div/div[7]/div[1]/button/div"));
		list.get(0).click();
		
		
		driver2.findElement(By.xpath("//*[@id=\":rf:\"]/div/button[1]/div")).click();
	
		
	}

}
