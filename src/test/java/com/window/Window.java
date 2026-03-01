package com.window;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.utility.BasicUtility;

public class Window {

	public static void main(String[] args) {

		BasicUtility b = new BasicUtility();
		WebDriver driver = b.openChrome("chrome", "https://demoqa.com/browser-windows");

		String bWindow = driver.getWindowHandle();
		System.out.println(bWindow);

		b.visibilitySingleElement(driver, 20, By.id("tabButton"));
		WebElement secondWindow = driver.findElement(By.id("tabButton"));
		secondWindow.click();

		Set<String> allWindow = driver.getWindowHandles();
		Iterator<String> itr = allWindow.iterator();

		while (itr.hasNext()) {
			String windo = itr.next();

			if (windo.equals(bWindow)) {
				continue;

			}
			driver.switchTo().window(windo);
			try {
				String text = driver.findElement(By.id("sampleHeading")).getText();
				System.out.println(text);
			} catch (Exception e) {
				e.getStackTrace();
			}
			

		}

	}

}
