
package com.fileupload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class AutoItDragDrop {

	public static void main(String[] args) {

		// Create BasicUtility object
		BasicUtility b = new BasicUtility();

		// launch ChromeBrowser
		WebDriver driver = b.openChrome("chrome", "https://demoqa.com/upload-download");

		// Scroll down page
		b.scrollByDown(driver, 1);

		// Create Actions class object
		Actions ac = new Actions(driver);

		
		
		// Use Explicit wait
		b.visibilitySingleElement(driver, 20, By.id("uploadFile"));

		// Find element
		WebElement e = driver.findElement(By.id("uploadFile"));
		ac.click(e).perform();

		// Execute AutoIT executable to handle browser upload file dialog
		try {
			Runtime.getRuntime().exec(System.getProperty("user.dir") + "\\Files\\ShortDragDrop.exe");

		} catch (Exception e2) {
			System.out.println("invalid file");
		}

	}

}
