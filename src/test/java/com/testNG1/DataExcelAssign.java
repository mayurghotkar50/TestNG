package com.testNG1;

import java.util.Date;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.utility.ExcelUtility;

public class DataExcelAssign {

	@DataProvider(name="exceldata")
	public Object[][] getData(){
	ExcelUtility e=new ExcelUtility();
	return e.getExcelDataMam();
	}
	
	@Test(dataProvider = "exceldata")
	public void excelread(String name,String email,Date dob,Double age,Double salary,boolean result) {
		System.out.println(name);
		System.out.println(email);
		System.out.println(dob);
		System.out.println(age);
		System.out.println(salary);
		System.out.println(result);
				
	}
}
