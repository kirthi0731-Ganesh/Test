package org.data;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.sample.BaseClass;


public class DataDrivenFrameWork {

	
	
	public static  void main(String[] args) throws Exception {
		
	  
		//To read a data
		File f = new File("C:\\Users\\vinit\\eclipse-workspace\\MavenDemoFrst\\excel\\excel_examples.xlsx ");
		
		//to read a file
		FileInputStream fs = new FileInputStream(f);
		
		//To read a exact file format
		
	Workbook w = new XSSFWorkbook(fs);
	
	//workbook-sheet--row---cell---data
	//to get sheet from the workbook interface
	
	 Sheet s = w.getSheet("Examples");
			
	//to get the row in sheet interface
	
	// Row r= s.getRow(4);
		
	//to get the cell from row interface
	 
	 //Cell c = r.getCell(3);
	 
	 //System.out.println(c);
		
		//to get all rows
	 
	 for (int i = 0; i<s.getPhysicalNumberOfRows(); i++) {
		 
		 Row r= s.getRow(i);
	
		//to get all datas 
		 
		for (int j = 0; j<r.getPhysicalNumberOfCells(); j++) {
		
			Cell c = r.getCell(j);
			
		//to get the type
			
			int cellType = c.getCellType();
		  
			if (cellType==1) {
				
				String value =c.getStringCellValue();
				System.out.println(value);
			 
				
			}
		   
			else if(DateUtil.isCellDateFormatted(c)) {
				
				Date dd1 = c.getDateCellValue();
			    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY");
			    String value = sdf.format(dd1);
			    System.out.println(value);
			}
		 
			else {
				double d = c.getNumericCellValue();
				String value = String.valueOf(d);
				System.out.println(value);
			}
		 
		 
	}	
	}
	
}}
