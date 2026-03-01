package com.frame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.utility.BasicUtility;

public class EX1 {

	public static void main(String[] args) {

		BasicUtility b = new BasicUtility();
		WebDriver driver = b.openChrome("chrome", "https://demoqa.com/frames");

		b.scrollByDown(driver, 1);

		b.visibilitySingleElement(driver, 25, By.id("frame1"));
		WebElement f1 = driver.findElement(By.id("frame1"));

		driver.switchTo().frame(f1);

		WebElement data = driver.findElement(By.id("sampleHeading"));
		System.out.println(data.getText());

		driver.switchTo().defaultContent();

		b.visibilitySingleElement(driver, 25, By.id("frame2"));
		WebElement f2 = driver.findElement(By.id("frame2"));

		driver.switchTo().frame(f2);

		WebElement f2data = driver.findElement(By.id("sampleHeading"));
		System.out.println(f2data.getText());

		driver.switchTo().defaultContent();

	}

}
