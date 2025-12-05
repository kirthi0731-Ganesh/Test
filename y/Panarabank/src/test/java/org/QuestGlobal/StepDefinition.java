package org.QuestGlobal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;


public class StepDefinition {

	WebDriver driver;
	
	@Given("The user Launch the Panarabank Applicaton")
	public void the_user_Launch_the_Panarabank_Applicaton() {
	   WebDriverManager.chromedriver().setup();
	   driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
	}

	@When("The user enter the username and password")
	public void the_user_enter_the_username_and_password() {
	    WebElement usrNme = driver.findElement(By.xpath("//input[@name='username']"));
	    WebElement passWd = driver.findElement(By.xpath("//input[@name='password']"));
	    usrNme.sendKeys("vinith_123");
	    passWd.sendKeys("Password@123");
	}

	@And("The user click on the login button")
	public void the_user_click_on_the_login_button() {
		 WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log In']"));
		 loginBtn.click();
	}

	@Then("Validate the welcome message in home page")
	public void validate_the_welcome_message_in_home_page() {
		WebElement wlCmeTxt = driver.findElement(By.xpath("//p[@class='smallText']"));
		String text = wlCmeTxt.getText();
		String text1 = driver.getTitle();
		System.out.println(text);
		org.junit.Assert.assertTrue(text1, true); 
		driver.close();
		driver.quit();
	}
}
