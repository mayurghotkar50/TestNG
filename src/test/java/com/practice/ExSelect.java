package com.practice;

import java.util.List;

import org.checkerframework.checker.units.qual.s;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.utility.BasicUtility;

public class ExSelect {

	public static void main(String[] args) {

		BasicUtility b = new BasicUtility();
		WebDriver driver = b.openChrome("chrome", "https://demoqa.com/select-menu");
		
		b.scrollByDown(driver, 1);
		
		WebElement ele = driver.findElement(By.id("cars"));
		ele.click();
		
		Select sc = new Select(ele);
		sc.selectByValue("audi");
		sc.selectByIndex(0);
		sc.deselectByVisibleText("Saab");
		System.out.println(sc.getAllSelectedOptions());
	}

}
