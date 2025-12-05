package seleniumtest;

import java.awt.Robot;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SeleniumRevision {

	private static WebElement Webelement;

	public static void sendDOB(String date, WebElement Element) { // now take string 12/12/2020 driverfrind id
		for (char digit : date.toCharArray()) { // [1] [2] [/] [1] [2] [/] [2] [0] [2] [0]

			Element.sendKeys(String.valueOf(digit));
		}
	}

	public static void main(String[] args) throws InterruptedException {
		// to launch the browser
		System.setProperty("webdriver.chrome.driver", "driver\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		// to maximize the w
		// Options t = d.manage();
		// Window w = t.window();
		// w.maximize();

		// driver.manage().window().maximize();

		// to launch the URL
		/*
		 * driver.get("https://thinking-tester-contact-list.herokuapp.com/");
		 * 
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 * 
		 * WebElement booksText =
		 * driver.findElement(By.xpath("//*[starts-with(text(),'Books published by')]"))
		 * ; System.out.println("Extracted Text: " + booksText.getText());
		 * driver.quit();
		 * 
		 * //WebElement softwareBlogLink =
		 * driver.findElement(By.xpath("//a[text()='Software Blog']"));
		 * //softwareBlogLink.click();
		 * 
		 * 
		 * String pageTitle = driver.getTitle(); System.out.println("Page Title: " +
		 * pageTitle);
		 * 
		 * String currentURL = driver.getCurrentUrl();
		 * System.out.println("Current URL: " + currentURL);
		 * 
		 * // Step 4: (Optional) Get a part of the page source String pageSource =
		 * driver.getPageSource(); System.out.println("Page Source Length: " +
		 * pageSource.length());
		 * 
		 * 
		 * 
		 * WebElement hr= driver.findElement(By.xpath("//a[text()='here']"));
		 * hr.click(); WebElement drpdwn= driver.findElement(By.
		 * xpath("(//div[@class='aether-dropdown__indicators css-1wy0on6'])[1]"));
		 * drpdwn.click(); driver.findElement(By.
		 * xpath("//div[@id='react-select-2-listbox']//div[text()='No Environment']")).
		 * click();
		 * 
		 */
		/*
		 * driver.get("https://www.facebook.com/");
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); WebElement
		 * user=driver.findElement(By.id("email")); user.sendKeys("kirthika");
		 * WebElement pass=driver.findElement(By.id("pass"));
		 * pass.sendKeys("kirthika555"); System.out.println("User: " +
		 * user.getAttribute("value")); System.out.println("Password: " +
		 * pass.getAttribute("value"));
		 * driver.findElement(By.xpath("//button[@name='login']")).click();
		 * driver.quit();
		 */
		driver.get("https://www.amazon.com/");

		driver.manage().window().maximize();

		/*
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 * 
		 * driver.findElement(By.id("userName")).sendKeys("6381259505");
		 * 
		 * driver.findElement(By.id("checkUser")).click();
		 * 
		 * driver.findElement(By.id("j_username_new")).sendKeys("kirthi0731@gmail.com");
		 * 
		 * driver.findElement(By.id("j_name")).sendKeys("kirthi");
		 * 
		 * 
		 * 
		 * driver.findElement(By.id("j_dob")).clear();
		 * 
		 * sendDOB("31/07/1997",driver.findElement(By.id("j_dob"))); '
		 * driver.findElement(By.id("j_password")).sendKeys("kirthika");
		 * 
		 * driver.findElement(By.id("userSignup")).click();
		 * 
		 * driver.findElement(By.id("inputValEnter")).sendKeys("womens clothing");
		 */
		/*
		 * driver.findElement(By.id("autocomplete")).sendKeys("mobiles");
		 * 
		 * driver.findElement(By.xpath("//a[text()='Search']")).click();
		 * 
		 * driver.findElement(By.id("det_img_153464009")).click();
		 */
		/*
		 * WebElement srch = driver.findElement(By.id("headerInput"));
		 * 
		 * srch.sendKeys("toys");
		 * 
		 * driver.findElement(By.className("desktop-submit")).click();
		 * 
		 * // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 * 
		 * driver.findElement(By.className("img-responsive")).click();
		 * 
		 * for (String win : driver.getWindowHandles()) { driver.switchTo().window(win);
		 * }
		 * 
		 * 
		 * driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		 *
		 
		 */
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.findElement(By.className("a-button-text")).click();
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("headphone");
		
		driver.findElement(By.xpath("//input[@value='Go']")).click();
		
		driver.findElement(By.xpath("(//span[contains(text(),'Amazon Echo Buds with Active Noise Cancellation ')])[1]")).click();
		
		String parentID = driver.getWindowHandle();
        Set<String> allIDs = driver.getWindowHandles();

        for (String id : allIDs) {
            if (!id.equals(parentID)) {
                driver.switchTo().window(id);
            }}
        
                driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
                

		
		
		

		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
}}