package com.exceldata;

import java.io.FileInputStream;
import java.lang.invoke.SwitchPoint;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MulData {

	public static void main(String[] args) {

		try {
			FileInputStream file = new FileInputStream("./ExcelFiles/String.xlsx");
			Workbook wb = WorkbookFactory.create(file);
			Sheet s1 = wb.getSheet("Sheet2");

			for (int k = 1; k < s1.getLastRowNum(); k++) { // for row
				for (int i = 0; i < s1.getRow(k).getLastCellNum(); i++) { // for cell

					CellType ct = s1.getRow(k).getCell(i).getCellType();

					switch (ct) {

					case STRING:
						System.out.println(s1.getRow(k).getCell(i).getStringCellValue());
						break;

					case NUMERIC:
						if (DateUtil.isCellDateFormatted(s1.getRow(k).getCell(i))) {
							System.out.println("Date");

							Date dt = s1.getRow(k).getCell(i).getDateCellValue();

							SimpleDateFormat sdf = new SimpleDateFormat();
							System.out.println(sdf.format(dt));

						} else {
							System.out.println(s1.getRow(k).getCell(i).getNumericCellValue());

						}
						break;
					
					case FORMULA:
						System.out.println(s1.getRow(k).getCell(i).getCellFormula());
						break;

					case BOOLEAN:
						System.out.println(s1.getRow(k).getCell(i).getBooleanCellValue());
						break;
					
					case BLANK:
						System.out.println("cell is blank");
						break;
					
					case ERROR:
						System.out.println("cell has error");
						break;

					}

				}
			}

		} catch (Exception e) {
		}

	}

}
