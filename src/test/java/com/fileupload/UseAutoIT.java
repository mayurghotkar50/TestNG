package com.fileupload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class UseAutoIT {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://demoqa.com/upload-download");
		
		b.scrollByDown(driver, 1);
		Actions ac=new Actions(driver);
		
		b.visibilitySingleElement(driver, 20,By.id("uploadFile"));
		WebElement e=driver.findElement(By.id("uploadFile"));
		ac.click(e).perform();
		
		try {
			Runtime.getRuntime().exec(System.getProperty("user.dir") +"\\Files\\FileUpload.exe");

		} catch (Exception e2) {
			System.out.println("invalid file");
		}
		}

}
