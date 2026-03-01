package com.exceldata;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteData {

	public static void main(String[] args) {

		try {
			FileInputStream f = new FileInputStream("./ExcelFiles/String.xlsx");
			Workbook wb = WorkbookFactory.create(f);
			Sheet s1 = wb.getSheet("StringSheet");

			s1.getRow(1).createCell(3).setCellValue("pass");
			s1.getRow(2).createCell(3).setCellValue("pass");
			s1.getRow(3).createCell(3).setCellValue("fail");
			s1.getRow(4).createCell(3).setCellValue("pass");

			FileOutputStream fn = new FileOutputStream("./ExcelFiles/String.xlsx");
			wb.write(fn);
			wb.close();
			fn.close();

			Row r1 = s1.getRow(4);
			for (int i = 0; i < r1.getLastCellNum(); i++) {
				Cell cell = r1.getCell(i);
				System.out.println(cell.getStringCellValue());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
