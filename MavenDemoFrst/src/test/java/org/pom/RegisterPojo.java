package org.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.sample.BaseClass;

public class RegisterPojo extends BaseClass{

	
	public RegisterPojo() {
	
	PageFactory.initElements(driver, this);	
		
	}
	
	
	//private WebElements
	//WebElement s=driver.findElement(By.id("email"));
	
	
	@FindBy(id="username")
	private WebElement username;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(xpath = "//input[@type='Submit']")
	private WebElement loginbtn;
   
	@FindBys({
	    @FindBy(id="tlz8v"),
	    @FindBy(name="passwod"),
	    @FindBy(xpath="//input[@type='Submit']']"),
		
	})
	 private WebElement bysBtnRegister;
	
	@FindAll({
	    @FindBy(id="tlz8v"),
	    @FindBy(name="passwod"),
	    @FindBy(xpath="//input[@type='Submit']']"),
		
	})
	private WebElement allBtnRegister;
	
	
	
	
	
	//Select getters and Setters
	
	
	
	public WebElement getAllBtnRegister() {
		return allBtnRegister;
	}

	public WebElement getBysBtnRegister() {
		return bysBtnRegister;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
