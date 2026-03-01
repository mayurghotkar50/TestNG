

package com.exceldata;

import java.io.FileInputStream;
import java.nio.file.Path;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MtdWorkbook {

	public static void main(String[] args ) {
		System.out.println("start");
		
		try {
			//String path =System.getProperty("user.dir") +"\\ExcelFiles\\String.xlsx";
			//FileInputStream file=new FileInputStream(path);
			
			FileInputStream file=new FileInputStream("./ExcelFiles/String.xlsx");

			Workbook wb= WorkbookFactory.create(file);
			
			int TotalSheet = wb.getNumberOfSheets();
			System.out.println("total sheet: " +TotalSheet);
			
			String sheetname=wb.getSheetName(1);
			System.out.println("sheet name "+sheetname);
			
			int sheetindex =wb.getSheetIndex("StringSheet");
			System.out.println("sheetindex "+sheetindex);
			
			System.out.println("*********");
			for (int i=0;i<TotalSheet;i++) {
				System.out.println(wb.getSheetName(i));
			}
			
		} catch (Exception e) {
			System.out.println("invalid file");
			e.printStackTrace();
		}
		
		System.out.println("ends");
		
	}

}