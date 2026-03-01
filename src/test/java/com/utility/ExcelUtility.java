package com.utility;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public static void main(String[] args) {
	}
		
	public String gettSheet(String filePath, String sheetname, int rowNum, int cellnum) {
			
			try {
				
				FileInputStream file=new FileInputStream(filePath);
				Workbook wb= WorkbookFactory.create(file);
				return wb.getSheet(sheetname).getRow(rowNum).getCell(cellnum).getStringCellValue();
				
			} catch (Exception e) {
				e.printStackTrace();
				return null;

			}
		}
		
	
	public Object[][] getExcelData() {
		Object[][] ar=new Object[3][6];
		try {
						
			FileInputStream file=new FileInputStream("./ExcelFiles/String.xlsx");
			Workbook wb= WorkbookFactory.create(file);
			Sheet s1 = wb.getSheet("Sheet2");

			for (int k = 1; k <= s1.getLastRowNum(); k++) { // for row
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
			e.printStackTrace();
			}
		return ar;	
	}
	

	public Object[][] getExcelDataNew() {
		Object[][] ar=new Object[3][6];
		try {
			
			
			FileInputStream file=new FileInputStream("./ExcelFiles/String.xlsx");
			Workbook wb= WorkbookFactory.create(file);
			Sheet s1 = wb.getSheet("Sheet2");

			for (int k = 1; k <= s1.getLastRowNum(); k++) { // for row
				for (int i = 0; i < s1.getRow(k).getLastCellNum(); i++) { // for cell
				
					Cell cell=s1.getRow(k).getCell(i);

					CellType ct = cell.getCellType();

					switch (ct) {

					case STRING:
					ar[k-1][i]=	cell.getStringCellValue();
						break;

					case NUMERIC:
						if (DateUtil.isCellDateFormatted(s1.getRow(k).getCell(i))) {
							System.out.println("Date");

							ar[k-1][i]=	cell.getDateCellValue();

							
						} else {
							ar[k-1][i]=	cell.getNumericCellValue();

						}
						break;
					
					case FORMULA:
						ar[k-1][i]=	cell.getCellFormula();
						break;

					case BOOLEAN:
						ar[k-1][i]=	cell.getBooleanCellValue();
						break;
					
					}

				}
			}
			} catch (Exception e) {
			e.printStackTrace();
			}
		return ar;
	}
	
	public Object[][] getExcelDataMam() {

			try {
				
				
				FileInputStream file=new FileInputStream("./ExcelFiles/String.xlsx");
				Workbook wb= WorkbookFactory.create(file);
				Sheet s1 = wb.getSheet("Sheet2");
				
				int rows = s1.getLastRowNum();        // data rows count
				int cols = s1.getRow(0).getLastCellNum();

				Object[][] ar = new Object[rows][cols];

				int rowIndex = 0;   // for array

				for (int k = 1; k <= rows; k++) {   // Excel starts from 1 (skip header)

				    for (int i = 0; i < cols; i++) {

				        Cell cell = s1.getRow(k).getCell(i);

				        if (cell == null) {
				        		ar[rowIndex][i] = "";
				        }else if (cell.getCellType() == CellType.STRING) {
				            ar[rowIndex][i] = cell.getStringCellValue();
				        }
				        else if (cell.getCellType() == CellType.NUMERIC) {
				            if (DateUtil.isCellDateFormatted(cell)) {
				                ar[rowIndex][i] = cell.getDateCellValue();
				            } else {
				                ar[rowIndex][i] = cell.getNumericCellValue();
				            }
				        }
				        else if (cell.getCellType() == CellType.BOOLEAN) {
				            ar[rowIndex][i] = cell.getBooleanCellValue();
				        }
				    }
				     
				    rowIndex++;   // move to next array row
				}
				return ar;

				
		}catch (Exception e) {
			return null;

		
		}
			}		
	
}
			
			
			
			
		
	

