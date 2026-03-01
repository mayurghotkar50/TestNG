package com.exceldata;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.RowId;

import org.apache.commons.math3.geometry.spherical.oned.S1Point;
import org.apache.commons.math3.geometry.spherical.twod.S2Point;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellAddress;

public class MtdSheet {

	public static void main(String[] args) {
		
		try {
		//
			FileInputStream file=new FileInputStream("./ExcelFiles/String.xlsx");
		//
			Workbook wb=WorkbookFactory.create(file);
		//	
			Sheet s1=wb.getSheet("StringSheet");
			
			int lastRowNum =s1.getLastRowNum();
			System.out.println("last row number: "+lastRowNum);
			
			int physicalNum=s1.getPhysicalNumberOfRows();
			System.out.println("physical num of row "+physicalNum);
		//	
			Row r1=s1.getRow(1);
			
			int lastcellnum=r1.getLastCellNum();
			System.out.println("last cell num "+lastcellnum);
			
			int physicalCellnum=r1.getPhysicalNumberOfCells();
			System.out.println("physical num cell "+physicalCellnum);
			
			
		
		
		
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
