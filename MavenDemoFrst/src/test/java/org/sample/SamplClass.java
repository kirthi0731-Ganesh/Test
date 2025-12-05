package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pom.RegisterPojo;

public class SamplClass extends BaseClass{
	
	public static void main(String[] args) throws Exception {
		
		browserLaunch();
		
		maxBrowser();
		
		loadURL("https://adactinhotelapp.com/");
		
		pagetitle();
		
		String t=pageURL();
		System.out.println(t);
		screenshot();
	
	
	RegisterPojo R = new RegisterPojo(); 
	driver.navigate().refresh();
	
	passkey(R.getUsername(),"kirthika123");
	passkey(R.getPassword(),"kirthika");

	btnclick(R.getLoginbtn());
	
	driver.navigate().refresh();
	
	passkey(R.getUsername(),"Ganesh");
	passkey(R.getPassword(),"123456");
	screenshot();
	//btnclick(R.getLoginbtn());
	
	driver.navigate().refresh();
	
	passkey(R.getUsername(),"Chethra");
	passkey(R.getPassword(),"000000");
	
	btnclick(R.getAllBtnRegister());
	screenshot();
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		screenshot();
	    browserClose();	
		
		screenshot();
		
		pagesource();
		
		closeBrowser();
		
		quit();
		
		switchto();
		
		acceptAlert();
		
		dismissAlert();
		
		navigateback();
		
		navigateforward();
		
		implicitwait(10);
		
		waitForClickable(driver, null, 20);
		
		
		
		
	
		
	}
}