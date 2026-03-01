package com.testNG1;

import org.testng.annotations.Test;

import com.utility.BasicUtility;

public class ParallelTestingChrome {

	@Test
	public void chrome() {
		BasicUtility  bu = new BasicUtility();
		bu.Launch("chrome","https://www.flipkart.com/");
			
		
	}
}
