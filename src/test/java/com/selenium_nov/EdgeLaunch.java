package com.selenium_nov;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeLaunch {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver","./driver/msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
	}

}
