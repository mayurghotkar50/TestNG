package com.action;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class Action1 {

	public static void main(String[] args) {

		BasicUtility bu = new BasicUtility();
		WebDriver driver= bu.Launch("chrome","https://demoqa.com/droppable");
		
		bu.scrollByDown(driver, 2);
		
		Actions ac = new Actions(driver) ;
		WebElement src = driver.findElement(By.id("draggable"));
		WebElement des = driver.findElement(By.id("droppable"));
		ac.dragAndDrop(src, des);
		ac.clickAndHold(src);
		
		
		ac.perform();

		

	}

}
