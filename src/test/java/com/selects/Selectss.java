package com.selects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.utility.BasicUtility;

public class Selectss {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://demoqa.com/select-menu");
		
		b.scrollByDown(driver, 1);
		
		b.visibilitySingleElement(driver, 20, By.id("withOptGroup"));
		WebElement ele=driver.findElement(By.id("withOptGroup"));
		ele.click();
		
		driver.findElement(By.id("react-select-2-option-0-0")).click();

	}

}
