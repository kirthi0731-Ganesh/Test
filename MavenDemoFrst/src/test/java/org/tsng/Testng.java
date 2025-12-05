package org.tsng;

import java.util.Date;

import javax.tools.FileObject;

import org.jspecify.annotations.Nullable;
import org.junit.AfterClass;
import org.openqa.selenium.By;
import org.pom.RegisterPojo;
import org.sample.BaseClass;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.beust.jcommander.Parameter;

public class Testng extends BaseClass{
	
	
	@BeforeMethod
	
	private void Excecutedalltestcesesbefore() {
		Date d=new Date();
		System.out.println(d);

	}
	
	@BeforeClass
	private  void Excecutingbeforeandaftereachtestcase() {
		browserLaunch();
		maxBrowser();

	}
	@org.testng.annotations.AfterClass
	private static void Excecutingbeforeandbefore() {
		browserClose();
	}	
	
	 @AfterMethod
		private void Excecutedalltestcesesafter() {
			Date d=new Date();
			System.out.println(d);
			
		}

	
//   @Parameters ({"Name","Email"})
	@Test
	 public void tc101(String s,String b) {
		loadURL("https://adactinhotelapp.com/");
		System.out.println("testcase 2");
		driver.findElement(By.id("username")).sendKeys("kirthika");
		
//		
//
	}
	 @Test
	    private void tc101() { 
		loadURL("https://adactinhotelapp.com/");
		String title = driver.getTitle();
		//HardAssert
		Assert.assertEquals("please check your title", "Adactin", title);
		
		//Assert.assertTrue(title.containn .3..s("adactin"),"please correct title name");
		driver.findElement(By.id("username")).sendKeys("ika");
		driver.findElement(By.id("password")).sendKeys("122");
		//Assert.assertTrue(title.contains("adactin"),"please correct title name");

		 driver.findElement(By.id("login")) .click();
		  
		  }
	 
	 
  
	@Test
	private void tc102 () {
		loadURL("https://adactinhotelapp.com/");
		String y = pageURL();
		System.out.println("testcase 3");
		 RegisterPojo r = new RegisterPojo();
		 //softassert
		 //SoftAssert s= new SoftAssert();
		 //s.assertEquals(y, "https://adactinhotelap", "please give valid url for hotel application");
		 //s.assertTrue(y.equals("https://adactinhotelapp.com/"),"please give correct url" );
		 passkey(r.getUsername(), "XXX@gmail.com");
		 passkey(r.getPassword(), "YYY");
		 btnclick(r.getLoginbtn());

	}
	
	
    @Test
    private void tc103() { 
	loadURL("https://adactinhotelapp.com/");
	String title = driver.getTitle();
	//HardAssert
	//Assert.assertTrue(title.contains("adactin"),"please correct title name");
	driver.findElement(By.id("username")).sendKeys("ika");
	driver.findElement(By.id("password")).sendKeys("122");
	  
	  
	  }}
	 
	/*@DataProvider(name="data")
	private Object getData() {
		return new Object[] [] {
			{"abc123@gmail.com","abc123#"},
			{"mno123@gmail.com","mn0123#"},
			{"xyz123@gmail.com","xyz123#"},
            {" "," "}
		};*/
	

		

			

