package Assignment;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import com.utility.BasicUtility;

public class Flipkart {

	public static void main(String[] args) {

		BasicUtility bu = new BasicUtility();

		// launch chrome browser
		WebDriver driver = bu.openChrome("chrome", "https://www.flipkart.com/"
				+ "search?sid=tyy%2C4io&otracker=CLP_Filters&p%5B%5D=facets.brand%255B%255D%3Dvivo");
		
		//use scroll down method 
		bu.scrollByDown(driver, 18);

		//find option 1 
		bu.visibilitySingleElement(driver, 30, By.xpath("//a[@class=\"i2eZXn paN7Fu\"]"));
		WebElement ele1 = driver.findElement(By.xpath("//a[@class=\"i2eZXn paN7Fu\"]"));
		
		//here store class atribute in classs use for validation
		String classs = ele1.getAttribute("class");

		// validate 1 is selected or not by using assert
		Assert.assertTrue(classs.contains("paN7Fu"), " 1 not selected by default");

		System.out.println("1  selected bydefault");
		System.out.println();

		// wait until product list loads
		bu.visibilitySingleElement(driver, 30, By.xpath("//div[contains(@class,'RG5Slk')]"));

		// get all mobile names
		List<WebElement> mobileNames = driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));

		System.out.println("Total mobiles found: " + mobileNames.size());
		System.out.println("mobile name from first option");

		//print all mobile name 
		for (WebElement mobile : mobileNames) {
			System.out.println(mobile.getText());
		}

		// for option 2
		System.out.println();
		System.out.println("*****************************************************");
		System.out.println("");
		
		//find option 2
		bu.visibilitySingleElement(driver, 30, By.xpath("//a[@class=\"i2eZXn\"][1]"));
		WebElement opt2 = driver.findElement(By.xpath("//a[@class=\"i2eZXn\"][1]"));
		opt2.click();

		bu.scrollByDown(driver, 18);

		// get all mobile names
		List<WebElement> mobileNames2 = driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));

		//total number of mobile
		System.out.println("Total mobiles found: " + mobileNames2.size());
		System.out.println("mobile name from second option");
		
		//print all mobile name in option 2
		for (WebElement mobile : mobileNames2) {
			System.out.println(mobile.getText());
		}

	}

}
