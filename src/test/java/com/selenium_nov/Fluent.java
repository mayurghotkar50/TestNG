package com.selenium_nov;

import java.nio.channels.NonWritableChannelException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Fluent {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver","./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://online.actitime.com/mghotkar/login.do");
		
		FluentWait<WebDriver> wt = new FluentWait<WebDriver>(driver);
		wt.withTimeout(Duration.ofSeconds(20));
		wt.pollingEvery(Duration.ofSeconds(5));
		wt.ignoring(Exception.class);
		
		driver.findElement(By.id("username")).sendKeys("rakeshphalke94@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("Moto@123");
		wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a#loginButton")));
		driver.findElement(By.cssSelector("a#loginButton")).click();
		


		
		
	}

}
