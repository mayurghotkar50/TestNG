package com.selects;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.utility.BasicUtility;

//select is specifically use for dropdown created using HTML tag<select>
//in this program not select tag that why we not using select

public class Ex1 {

	public static void main(String[] args) {

		BasicUtility but = new BasicUtility();
		WebDriver driver=but.openChrome("chrome","https://demoqa.com/select-menu");
		but.scrollByDown(driver, 1);
		
		but.visibilitySingleElement(driver, 20, By.id("withOptGroup"));
		WebElement e= driver.findElement(By.id("withOptGroup"));
		e.click();
		
		driver.findElement(By.id("react-select-2-option-0-1")).click();
		
		
		
		
		
		
		
	}

}
