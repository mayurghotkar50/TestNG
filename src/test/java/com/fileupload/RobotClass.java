package com.fileupload;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class RobotClass {

	public static void main(String[] args) {

		BasicUtility bu=new BasicUtility();
		WebDriver driver=bu.openChrome("chrome","https://practice-automation.com/file-upload/");
		
		Actions ac=new Actions(driver);
		bu.visibilitySingleElement(driver, 20,By.id("file-upload"));
		WebElement ele=driver.findElement(By.id("file-upload"));
		ac.click(ele).perform();
		
		//for copy path to clipboard
		try {
		String s=System.getProperty("user.dir")+"\\Files\\Mayur.txt";
		StringSelection sel=new StringSelection(s);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel,null);
		
		
		//Robot class object use to paste copy path
		
			Robot r= new Robot();
			r.setAutoDelay(1000);
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_V);
			r.keyRelease(KeyEvent.VK_V);
			r.keyRelease(KeyEvent.VK_CONTROL);
			
		//to click on open button
			r.keyPress(KeyEvent.VK_ENTER);
			r.keyRelease(KeyEvent.VK_ENTER);
		
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
