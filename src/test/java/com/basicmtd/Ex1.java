package com.basicmtd;

import java.time.Duration;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utility.BasicUtility;

public class Ex1 {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver= b.Launch("chrome","https://online.actitime.com/mghotkar/login.do");
		WebDriverWait wt=new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.findElement(By.id("username")).sendKeys("rakeshphalke94@gmail.com");
		
		driver.findElement(By.name("pwd")).sendKeys("Moto@123");
		
		driver.findElement(By.cssSelector("a#loginButton")).click();
		
		wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath
				("//*[@id=\\\"sideNavigationId\\\"]/div[3]/div/div/a[1]/span/span")));
		WebElement ele1=driver.findElement(By.xpath("//*[@id=\"sideNavigationId\"]/div[3]/div/div/a[1]/span/span"));
		System.out.println(ele1.getText());
	}

}
