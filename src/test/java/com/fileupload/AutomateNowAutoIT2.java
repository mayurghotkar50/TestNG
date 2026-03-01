package com.fileupload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class AutomateNowAutoIT2 {
	

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://practice-automation.com/file-upload/");
		
		Actions ac=new Actions(driver);
		
		b.visibilitySingleElement(driver, 20,By.id("file-upload"));
		WebElement e=driver.findElement(By.id("file-upload"));
		ac.click(e).perform();
		
		try {
			Runtime.getRuntime().exec(System.getProperty("user.dir") +"\\Files\\FileUpload.exe");

		} catch (Exception e2) {
			System.out.println("invalid file");
		}
		
		}

}
