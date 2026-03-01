package com.propertyfile;

import java.io.FileInputStream;
import java.util.Properties;

public class Ex1 {

	public static void main(String[] args) {

		try {
			FileInputStream file=new FileInputStream("./PropertiesFiles/config.properties");
			Properties prop=new Properties();
			prop.load(file);
			String browser=prop.getProperty("bName");
			System.out.println(browser);
			String url=prop.getProperty("url");
			System.out.println(url);
			String username=prop.getProperty("userName");
			System.out.println(username);
			String password=prop.getProperty("password");
			System.out.println(password);

				
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
