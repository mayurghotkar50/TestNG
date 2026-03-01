package Assignment;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.utility.BasicUtility;

public class DeleteAlert {

	public static void main(String[] args) {

	
		BasicUtility bu=new BasicUtility();
		
		//lauch chrome browser
		WebDriver driver=bu.openChrome("chrome","https://online.actitime.com/mghotkarr/timetrack/enter.do");
		
		//find element enter user name and password
		driver.findElement(By.id("username")).sendKeys("ghotkarmayurrr@gmail.com");
				
		driver.findElement(By.name("pwd")).sendKeys("Moto@123");
		
		//click on login button
		driver.findElement(By.id("loginButton")).click();
		
		//Wait until visibility of task
		bu.visibilitySingleElement
		(driver, 30,(By.xpath("(//a[@class='pages-navigation-SideNavigation-sideLink--wcVW_11q'])[1]")));

		//find enter task option
		WebElement task=driver.findElement(By.xpath("(//a[@class='pages-navigation-SideNavigation-sideLink--wcVW_11q'])[1]"));
		
		task.click();
		
		//find search bar and enter customer name
		driver.findElement
		(By.xpath("(//input[@placeholder=\"Quick search by name ...\"])[1]")).sendKeys("Omkar");
		
		//here select customer 
		bu.visibilitySingleElement(driver, 30,(By.xpath("//span[@class=\"highlightToken\"]")) );
		driver.findElement(By.xpath("//span[@class=\"highlightToken\"]")).click();
	
		//here click on setting logo
		driver.findElement(By.xpath("(//div[@class=\"editButton\"])[19]")).click();
		
		//here click on action button
		Actions ac=new 	Actions(driver);
		bu.visibilitySingleElement(driver, 30,By.xpath("(//div[@class=\"actionButton\"])[1]"));
		driver.findElement(By.xpath("(//div[@class=\"actionButton\"])[1]")).click();	
		//here click on delete button
		driver.findElement(By.xpath("(//div[@class=\"deleteButton\"])[1]")).click();
		
		//here confirm delete
	WebElement delete=	driver.findElement(By.xpath("(//div[@class=\"submitBtn commitBtn greyButton\"])[1]"));
	delete.click();
	
	bu.presenceOfElement(driver, 40,By.xpath("//span[contains(text(),'deleted')]"));
	WebElement msg=driver.findElement(By.xpath("//span[contains(text(),'deleted')]"));
	String actualmsg=msg.getText();
	System.out.println(actualmsg);
	
	Assert.assertTrue(actualmsg.toLowerCase().contains("deleted"),"delete customer notification not displayed");
	driver.quit();
	
			}

}
