package com.fileupload;

import java.io.BufferedReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v109.performance.Performance;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class DragUpload {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://demoqa.com/upload-download");
		
		b.visibilitySingleElement(driver, 20,By.id("uploadFile"));
		WebElement el=driver.findElement(By.id("uploadFile"));
		
		Actions ac=new Actions(driver);
		
		
		ac.click(el).perform();
		//ac.dragAndDropBy(src, 200,200).perform();
		

	
		}

}
