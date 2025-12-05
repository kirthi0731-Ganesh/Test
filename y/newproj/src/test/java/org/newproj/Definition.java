package org.newproj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Definition {
	

	WebDriver driver;
	
	@Given("The User Launch the bank URL")
	 public void the_User_Launch_the_bank_URL() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
	}		
	
	@When("Enter the User name and Password")
	public void enter_the_User_name_and_Password() {
	   WebElement usrnme=driver.findElement(By.name("username"));
	   usrnme.sendKeys("kirthi");
	   WebElement pswd=driver.findElement(By.xpath("//input[@name='password']"));
		pswd.sendKeys("kirthi@123");
	}

	@And("Click on the Login Button")
	public void click_on_the_Login_Button() {
		driver.findElement(By.xpath("//input[@value='Log In']")).click();
		//get Commands 
		driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
		System.out.println(driver.getCurrentUrl());
		System.out.println("Browser opened");
		System.out.println(driver.getTitle());
		driver.navigate().back();
		System.out.println("navigate back");
		//Browser Commands
		driver.close();
		
		
		
	    	}


	/*@And("Validate the welcome text in home page")
	public void validate_the_welcome_message_in_home_page() {
		WebElement wlCmeTxt = driver.findElement(By.xpath("//p[@class='smallText']"));
		String text = wlCmeTxt.getText();
		String text1 = driver.getTitle();
		System.out.println(text);
		Browser
		//org.junit.Assert.assertTrue(text1, true); 
		
	}*/
	
	
	
	
   
	
	
	
	
	
	
	
	
	
	
	
	
	

}
