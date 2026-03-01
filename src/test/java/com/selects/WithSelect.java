package com.selects;

import java.nio.channels.SelectableChannel;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.utility.BasicUtility;

public class WithSelect {

	public static void main(String[] args) {

		BasicUtility b=new BasicUtility();
		WebDriver driver=b.openChrome("chrome","https://demoqa.com/select-menu");
		
		b.scrollByDown(driver,1);
		
		b.visibilitySingleElement(driver, 20, By.id("oldSelectMenu"));
		WebElement ele=driver.findElement(By.id("oldSelectMenu"));
		ele.click();
		
		Select sel=new Select(ele);
		sel.selectByValue("1");
		sel.selectByValue("2");
		sel.selectByIndex(3);
		sel.selectByVisibleText("Voilet");
		sel.selectByIndex(4);
		sel.getFirstSelectedOption();
		
			//deselect is work for only multiple select not for single
		//sel.deselectByIndex(4);

		List<WebElement> string=sel.getAllSelectedOptions();
		for(WebElement op:string){
		System.out.println(op.getText());
		}
		if(sel.isMultiple()) {
		sel.deselectAll();
		}
	}

}
