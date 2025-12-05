package org.demo;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;
import org.pom.RegisterPojo;
import org.sample.BaseClass;



public class JunitTask extends BaseClass{
	

	
	@Test
	public void tc1() {
		loadURL("https://adactinhotelapp.com/");
		driver.findElement(By.id("username")).sendKeys("kirthika");
	    Assert.assertTrue(false);
		driver.findElement(By.id("password")).sendKeys("12232");
		driver.findElement(By.name("login")).click();
	}   
   
	@BeforeClass
	public static void ExcecutionStarted() {
		System.out.println("Successfully started");  
	    
	}
	@Before
	public void startingTime() {
		browserLaunch();
		maxBrowser();
		Date d=new Date();
		System.out.println(d);
	}
	
	@Test
	public void tc2() {
		loadURL("https://adactinhotelapp.com/");
		driver.findElement(By.id("username")).sendKeys("ika");
		driver.findElement(By.id("password")).sendKeys("122");
		
	}


	@Test
	public void tc3() {
		loadURL("https://adactinhotelapp.com/");
		System.out.println("testcase 3");
		 RegisterPojo r = new RegisterPojo();
		 passkey(r.getUsername(), "ganeshchethra");
		 passkey(r.getPassword(), "5555");
		 btnclick(r.getLoginbtn());
		
	}
	@Ignore
	@Test
	public void tc4() throws Exception {
		loadURL("https://adactinhotelapp.com/");
	System.out.println("testcase 4");
	//getCellValueInExcel();
	driver.findElement(By.id("username")).sendKeys("ika");
	driver.findElement(By.id("password")).sendKeys("122");
	
	}	
	@After
	public void EndTime() {
		closeBrowser();
		Date d=new Date();
		System.out.println(d);
		
       
	}
	
	@AfterClass
	public  static void ExcecutionStop() {
		System.out.println("signoff");	
        
	}
	
	
	
}
