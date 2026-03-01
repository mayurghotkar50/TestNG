package com.testNG1;

import org.testng.annotations.Test;

import com.utility.BasicUtility;

public class ParallelTestingEdge {

	@Test
	public void chrome() {
		BasicUtility  bu = new BasicUtility();
		bu.Launch("edge","https://demoqa.com");
			
		
	}
}
