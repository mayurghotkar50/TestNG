package com.selenium_nov;

import java.security.Identity;
import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.BasicUtility;

public class Actitime {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		
		WebDriver driver= b.Launch("chrome","https://online.actitime.com/mghotkar/login.do");

			WebElement user=driver.findElement(By.id("username"));
			user.sendKeys("rakeshphalke94@gmail.com");
			
			WebElement pw=driver.findElement(By.name("pwd"));
			pw.sendKeys("Moto@123");
			
			WebElement button=driver.findElement(By.cssSelector("a#loginButton"));
			button.click();
			
			//we can write in this way also
			//driver.findElement(By.cssSelector("a#loginButton").click();
			
			List<WebElement> profilbtn = 
					driver.findElements(By.xpath("//button[@data-testid=\"popup_menu_button_profile\"]"));
			profilbtn.get(0).click();

			
			WebElement logout=
					driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
			logout.click();
	}

}
