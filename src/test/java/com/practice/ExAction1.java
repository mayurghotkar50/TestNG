package com.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class ExAction1 {

	public static void main(String[] args) {

		BasicUtility ba = new BasicUtility();
		WebDriver driver = ba.openChrome("chrome", "https://demoqa.com/droppable");
		Actions ac = new Actions(driver);

		ba.visibilitySingleElement(driver, 20,By.id("droppableExample-tab-revertable") );
		WebElement op=driver.findElement(By.id("droppableExample-tab-revertable"));
		ac.click(op).perform();

		//ba.visibilitySingleElement(driver, 20,By.id("revertable"));
		//WebElement src = driver.findElement(By.id("revertable"));
		ba.scrollByDown(driver, 1);

		ba.visibilitySingleElement(driver, 30,(By.xpath("//*[@id=\"notRevertable\"]")));
		WebElement src = driver.findElement(By.xpath("//*[@id=\"notRevertable\"]"));

		ba.visibilitySingleElement(driver, 30,(By.xpath("//*[@id=\"droppable\"]")));
		WebElement des = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		ac.clickAndHold(src).perform();
		ac.moveToElement(des).perform();
		ac.release(src).perform();
	}

}
