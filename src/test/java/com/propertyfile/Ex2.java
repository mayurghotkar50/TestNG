package com.propertyfile;

import java.io.FileInputStream;
import java.util.Properties;

public class Ex2 {

	public static void main(String[] args) {
		
		try {
			FileInputStream file=new FileInputStream ("./PropertiesFiles/config.properties");
			Properties prop=new Properties();
			prop.load(file);
			
			String browser=prop.getProperty("bName");
			System.out.println(browser);
			

			
		} catch (Exception e) {
		}
		
	}

}
