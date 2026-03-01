package com.utility;

import java.nio.channels.NonWritableChannelException;
import java.time.Duration;
import java.util.function.LongToDoubleFunction;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicUtility {

	WebDriver driver = null;

	// WebDriver driver //we can define also it is same
	public static void main(String[] args) {

		// BasicUtility b=new BasicUtility();
		// b.Launch("chrome","https://www.google.com/");
		// b.Launch("edge");
	}

	// here we can also write void and remove return statement then it also run
	public WebDriver Launch(String bName, String url) {

		if (bName.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
			driver = new ChromeDriver();
		} else if (bName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "./driver/msedgedriver.exe");
			driver = new EdgeDriver();

		} else {
			System.out.println("invald browser");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);
		return driver;
		
	}

	public WebDriver openChrome(String bName, String url) {

		if (bName.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
			driver = new ChromeDriver();
		} else {
			System.out.println("invalid");
		}
		// driver.get(url);
		driver.manage().window().maximize();
		driver.get(url);

		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		return driver;

	}

	// explicit wait for visisbility of single method
	// driver for controll browser //time for wait
	// here we use obj thats why we don't need to write for different located
	public void visibilitySingleElement(WebDriver driver, long time, By obj) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(time));
	
		wt.until(ExpectedConditions.visibilityOfElementLocated(obj));
	}

	// explicit wait method for visibility of multiple element element
	public void visibilityMulElements(WebDriver driver, long time, By obj) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(time));
		wt.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(obj));
	}
	
	public void presenceOfElement(WebDriver driver, long time, By obj) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(time));
		wt.until(ExpectedConditions.presenceOfElementLocated(obj));
	}
	
	

	// explicit for framevisibility
	public void frameVisibility(WebDriver driver, long time, By obj) {
		WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(time));
		wt.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(obj));
	}

	public void scrollByDown(WebDriver driver, int numOfScroll) {
		WebElement ele = driver.findElement(By.tagName("body"));
		for (int i = 0; i < numOfScroll; i++) {
			ele.sendKeys(Keys.PAGE_DOWN);
		}
	}

	public void scrollByUp(WebDriver driver, int numOfScroll) {
		WebElement ele = driver.findElement(By.tagName("body"));
		for (int i = 0; i < numOfScroll; i++) {
			ele.sendKeys(Keys.PAGE_UP);
		}

	}

}
