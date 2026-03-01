package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.google.inject.internal.util.Classes;
import com.utility.BasicUtility;

public class First {

	public static void main(String[] args) {
		
		//create basic utility object
		BasicUtility bu=new BasicUtility();
		
		//lauch chrome browser
		WebDriver driver=bu.openChrome("chrome","https://online.actitime.com/mghotkarr/timetrack/enter.do");
		
		//find element enter user name and password
		driver.findElement(By.id("username")).sendKeys("ghotkarmayurrr@gmail.com");
			
		driver.findElement(By.name("pwd")).sendKeys("Moto@123");
		
		//click on login button
		driver.findElement(By.id("loginButton")).click();
		
		//Wait until visibility of enter time track
		bu.visibilitySingleElement
		(driver, 20,(By.xpath("//*[@id=\"sideNavigationId\"]/div[3]/div/div/a[1]")));

		//find enter time track
		WebElement ett=driver.findElement(By.xpath("//*[@id=\"sideNavigationId\"]/div[3]/div/div/a[1]"));
		
		//store class attribute value from ett
		String classs=ett.getAttribute("class");
		
		
		//validate is selected or not by using assert
		Assert.assertTrue(classs.contains("SideNavigation-active"),"Enter time track not selected by drfault");
		
		System.out.println("enter time selected bydefault");
		
		
		

	}

}
