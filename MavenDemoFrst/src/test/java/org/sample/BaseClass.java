package org.sample;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void browserLaunch() {
	 driver = new ChromeDriver();
	
	}
	public static void maxBrowser() {
	driver.manage().window().maximize();	
	
	}
	 
	public static void loadURL(String url) {
	driver.get(url);	

	}
	public static void pagetitle() {
		String title =driver.getTitle();
		System.out.println(title);
	  }

	public static String pageURL() {
		String url=driver.getCurrentUrl();
		return url;

	} 
	  
	 public static void passkey(WebElement element, String text) {
		// WebElement username=driver.findElement(By.id("email"));
		 element.sendKeys(text);
		

	} 
	 public static void btnclick(WebElement element) {
		  element.click();
		
	 }
	 
	 public static void browserClose() {
		driver.close();
	}	  
		  
	 public static void screenshot() throws Exception	{
		TakesScreenshot t =(TakesScreenshot) driver;
		File source= t.getScreenshotAs(OutputType.FILE);
     File des = new File("C:\\Users\\vinit\\eclipse-workspace\\MavenDemoFrst\\screenshot\\login.png");
	FileUtils.copyFile(source, des);
	}	
	 
	 public static  String pagesource() {
	   return driver.getPageSource();	
	}
	 
	 public static void closeBrowser() {
		driver.close();

	 } 
	 public static void quit() {
		 driver.quit();
		
	 }	
	 public static void switchto() {
		driver.switchTo().alert();

	}
	 public static void acceptAlert() {
		driver.switchTo().alert().accept();
		
	}	
	 public static void dismissAlert() {
		driver.switchTo().alert().dismiss();

	}
	
	 public static void navigateback() {
		driver.navigate().back();

	}
	 public static void navigateforward() {
			driver.navigate().forward();

		}
	 public static void navigateRefresh() {
		driver.navigate().refresh();
	}	
		

	 public static void implicitwait(long time) {
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));

	}
	 public static WebElement  waitForClickable(WebDriver driver,By locator, int timeInSeconds) {
		 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		    return wait.until(ExpectedConditions.elementToBeClickable(locator));
	   
		}
		
	public static void getCellValueInExcel() throws IOException { 
	 File f = new File("C:\\Users\\vinit\\eclipse-workspace\\MavenDemoFrst\\excel\\excel_examples.xlsx ");
		FileInputStream fs = new FileInputStream(f);
		Workbook w = new XSSFWorkbook(fs);
		Sheet s = w.getSheet("Examples");
		
		Row r= s.getRow(1);
		Cell c = r.getCell(0);
		System.out.println("Cell Value: " + c);
		
	} }
	
	 
	 
	 
	 
	 
	 
	
	
	 
	 
	 
	 
	 
	 
	 
	
	 
		  
		  
		  
		  
	
	
	 
	 
	 
	
	  
	  
	  
	  








	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	  
	 
	
	

	
	
	
	


