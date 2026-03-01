package com.selenium_nov;

import java.security.Identity;
import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utility.BasicUtility;

public class Actitimeshort {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();


		
		
		
		WebDriver driver= b.Launch("chrome","https://online.actitime.com/mghotkar/login.do");

		//WebDriver it is interface use for browser automation
		//driver is referance object use to control browser 
		//launch method //"chrome" tell to open chrome // "link" open after browser open 

		//here we create explicit wait object
		//WebDriverWait is selenium class use to wait until specific condition execute 
		//wt is is ref //driver tell which browser wait//time to wait in second
		WebDriverWait
		wt=new WebDriverWait(driver, Duration.ofSeconds(20));
		
		
//find element help to find element by locator id "value".sendkey use to pass data to element
			driver.findElement(By.id("username")).sendKeys("rakeshphalke94@gmail.com");
			
			driver.findElement(By.name("pwd")).sendKeys("Moto@123");
			
			driver.findElement(By.cssSelector("a#loginButton")).click();
			
	//here we use explicit wait until visibility of all element in profile		
			wt.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[@data-testid=\"popup_menu_button_profile\"]")));
			List<WebElement> profilbtn = 
					driver.findElements(By.xpath("//button[@data-testid=\"popup_menu_button_profile\"]"));
			profilbtn.get(0).click();
			
			driver.findElement(By.xpath("/html/body/div[16]/div/div[1]/div[2]/div[1]/div[1]/div[1]/div/div[7]/div[2]/div/button[1]/div")).click();

				//driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
	}

}
