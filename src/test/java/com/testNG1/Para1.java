

	package com.testNG1;

	import org.openqa.selenium.WebDriver;
	import org.testng.annotations.Test;

	import com.utility.BasicUtility;

	public class Para1 {

		@Test 
		
		public void Demo() {
			BasicUtility bu=new BasicUtility();
			WebDriver driver=bu.openChrome("chrome","https://www.google.com/" );
		}
		
		@Test
		
		public void facebookend() {
			BasicUtility b=new BasicUtility();
			WebDriver driver=b.openChrome("chrome","https://www.facebook.com/");
		}
		
		

	}
	
	


