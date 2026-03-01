package com.action;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.utility.BasicUtility;

public class BuildPerfm {

	public static void main(String[] args) {

		BasicUtility ba= new BasicUtility();
		WebDriver dri=ba.openChrome("chrome","https://demoqa.com/droppable");
		
		ba.scrollByDown(dri, 1);
		
		Actions ac = new Actions(dri) ;
		
		ba.visibilitySingleElement(dri, 15, By.id("draggable"));
		WebElement src=dri.findElement(By.id("draggable"));
		
		ba.visibilitySingleElement(dri, 20,By.id("droppable"));
		WebElement des=dri.findElement(By.id("droppable"));
		
		ac.moveToElement(src).clickAndHold().moveToElement(des).release().build().perform();

	}

}
