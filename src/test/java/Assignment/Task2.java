package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import com.google.inject.internal.util.Classes;
import com.utility.BasicUtility;

public class Task2 {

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
		
		//Wait until visibility of task option
		bu.visibilitySingleElement
		(driver, 20,(By.xpath("//*[@id=\"sideNavigationId\"]/div[3]/a[1]/div")));

		//find Task option
		WebElement task=driver.findElement(By.xpath("//*[@id=\"sideNavigationId\"]/div[3]/a[1]/div"));
		task.click();
		
		//here use wait and find add(+) option
		bu.visibilitySingleElement(driver, 20,By.cssSelector(".addNewButton"));
		driver.findElement(By.cssSelector(".addNewButton")).click();
		
		//here find create new customer option
		bu.visibilitySingleElement(driver, 20,By.cssSelector(".createNewCustomer"));
		driver.findElement(By.cssSelector(".createNewCustomer")).click();

		//here find textbox for add name
		bu.visibilitySingleElement(driver, 20,By.cssSelector(".inputFieldWithPlaceholder.newNameField.inputNameField"));
		driver.findElement(By.cssSelector(".inputFieldWithPlaceholder.newNameField.inputNameField"))
		.sendKeys(" kiran");
		
		//here create Actions class object for write description
		Actions ac=new Actions(driver);
		
		//here find textbox for description
		bu.visibilitySingleElement(driver, 20,(By.xpath("//*[@id=\"customerLightBox_content\"]/div[2]/div[1]/div/div[1]/div[2]/div[2]/div/div[1]/div[1]")));
		WebElement description =driver.findElement(By.xpath("//*[@id=\"customerLightBox_content\"]/div[2]/div[1]/div/div[1]/div[2]/div[2]/div/div[1]/div[1]"));
		//perform actions to write description
		ac.moveToElement(description).click().sendKeys("nothing").build().perform();
		
		bu.visibilitySingleElement(driver, 20,By.xpath("//div[@class=\"selectedItem\" and normalize-space()=\"- Select Customer -\"]"));
		driver.findElement(By.xpath("//div[@class=\"selectedItem\" and normalize-space()=\"- Select Customer -\"]")).click();
		
		bu.visibilitySingleElement(driver, 30,By.xpath("//div[@class=\"itemRow cpItemRow \" and normalize-space()=\"Big Bang Company\"]"));
		driver.findElement(By.xpath("//div[@class=\"itemRow cpItemRow \" and normalize-space()=\"Big Bang Company\"]")).click();
			
		//here find and click on create customer
		bu.visibilitySingleElement(driver, 20,(By.xpath("//div[@class=\"components_button_label\" and normalize-space()=\"Create Customer\"]")));
		driver.findElement(By.xpath("//div[@class=\"components_button_label\" and normalize-space()=\"Create Customer\"]")).click();



		

	}

}
