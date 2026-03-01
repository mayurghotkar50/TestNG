
package com.exceldata;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class CellData {

	public static void main(String[] args) {

		try {
			FileInputStream file = new FileInputStream("./ExcelFiles/String.xlsx");
		
			Workbook wb = WorkbookFactory.create(file);
			
			Sheet s1=wb.getSheet("StringSheet");
			
			Row r1=s1.getRow(1);
			int lastrownum=s1.getLastRowNum();
			int lastcellnum=r1.getLastCellNum();
			
			
			//for single cell data
			Cell c0=r1.getCell(0);
			
			System.out.println(c0.getStringCellValue());
			Cell c1=r1.getCell(1);
			System.out.println(c1.getStringCellValue());
			Cell c2=r1.getCell(2);
			System.out.println(c2.getStringCellValue());
		
			
			//for all data in row 1
			System.out.println("*********");
			for(int i=0;i<lastcellnum;i++) {
				Cell cell =r1.getCell(i);
				System.out.println(cell.getStringCellValue());
			}
			
			System.out.println();
			System.out.println("**************");
			for(int i=0;i<lastrownum;i++) {
				Row r= s1.getRow(i);
				if(r==null) {
					continue;
				}

				for(int j=0;j<r.getLastCellNum();j++) {
					
					Cell cell =r.getCell(j);
					System.out.println(cell.getStringCellValue());
				}					
				System.out.println();

				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}

}
