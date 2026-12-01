package com.stepdefinition;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Support_Page extends BaseClass {
	
	public static ATUTestRecorder recorder;
	
	@Given("User Navigate to Support Home Page")
	public void user_navigate_to_support_home_page() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.get("https://support.navia.co.in/support/home");
		Thread.sleep(1000);
		
	}
	
	@Before
	public static void beforeStartTestCase() throws Exception {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder("D:\\Project\\Testing_NT\\Support_Page_Video",
				"RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();

	}

	@After
	public static void afterTestCase() throws Exception {

		recorder.stop();

		driver.manage().deleteAllCookies();

	}
	@When("User Click login button")
	public void user_click_login_button() throws InterruptedException {
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Thread.sleep(1000);
		 JavascriptExecutor js = (JavascriptExecutor) driver;
	     js.executeScript("window.scrollBy(0,500);");
	     Thread.sleep(1000);
	     
	     js.executeScript("window.scrollBy(0,500);");
	     Thread.sleep(1000);
	     
	     js.executeScript("window.scrollBy(0,500);");
	     Thread.sleep(1000);
	     
	     js.executeScript("window.scrollBy(0,500);");
	     Thread.sleep(1000);
	     
	     driver.findElement(By.xpath("//span[text()='Login']//parent::a")).click();
	     
	     Thread.sleep(1000);
		
	}
	@When("User Select The {string} Client Code")
	public void user_select_the_client_code(String string) throws InterruptedException {
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='ucc_value']")).click();
	     
	     driver.findElement(By.xpath("//input[@id='ucc_value']")).sendKeys(string);
		
	     Thread.sleep(1000);
		
	}
	@When("User Select The DOP {string} Year and {string} Month and {string} Date")
	public void user_select_the_dop_year_and_month_and_date(String string, String string2, String string3) throws InterruptedException {
	   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='dob_date']")).click();
	    
		WebElement year = driver.findElement(By.xpath("//select[@data-handler='selectYear']"));
		Select y=new Select(year);
		y.selectByVisibleText(string);
		
		Thread.sleep(1000);
	   
		WebElement month = driver.findElement(By.xpath("//select[@data-handler='selectMonth']"));
		Select m=new Select(month);
		m.selectByVisibleText(string2);
		
		Thread.sleep(1000);
		
		WebElement element = driver.findElement(By.xpath("//a[text()='"+string3+"']//parent::td"));
		Actions f=new Actions(driver);
		
		f.moveToElement(element).perform();
		f.click(element).perform();
		
		Thread.sleep(1000);
		
	}
	@When("User Click The Submit button")
	public void user_click_the_submit_button() throws InterruptedException {
	   
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[text()='Submit'])[1]")).click();
		Thread.sleep(1000);
		
	}

	@When("User Click The OTP Page")
	public void user_click_the_otp_page() throws InterruptedException {
	   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		
		    JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.open()");

			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

			driver.switchTo().window(tabs.get(1));
			driver.get("https://yopmail.com/");
			
			Thread.sleep(1000);
			WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
			yopMail.sendKeys("naviatesting@yopmail.com");
			
			Thread.sleep(1000);
			driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
			
			Thread.sleep(6000);

			WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
			refresh.click();
			
			Thread.sleep(2000);
			refresh.click();
			WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

			driver.switchTo().frame(iframe);

			Thread.sleep(3000);

			WebElement otp = driver.findElement(
					By.xpath("//span[contains(text(),'Your OTP')]"));
			String text2 = otp.getText();
		
			String text = text2.replaceAll("[^0-9]", "");
			System.out.println(text);

			driver.switchTo().defaultContent();

			Thread.sleep(1000);
			
			Set<String> windowHandles = driver.getWindowHandles();
			ArrayList<String> li = new ArrayList<String>(windowHandles);

			driver.switchTo().window(li.get(0));
			Thread.sleep(1000);

			driver.findElement(By.xpath("//input[@id='otpField']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@id='otpField']")).sendKeys(text);

			Thread.sleep(1000);
			driver.switchTo().window(li.get(1));
			Thread.sleep(1000);
			driver.close();
			Thread.sleep(1000);
			driver.switchTo().window(li.get(0));
			Thread.sleep(1000);
			driver.findElement(By.xpath("(//button[text()='Submit'])[2]")).click();
			Thread.sleep(1000);
			
			//driver.findElement(By.xpath("//button[@data-dhx-id='form_button_1']")).click();
			Thread.sleep(1000);
		
	}
	
	@When("User Move To Support Home Page")
	public void user_move_to_support_home_page() throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.navigate().to("https://support.navia.co.in/support/home");
		Thread.sleep(1000);
		
	}
	@When("User Select The {string} Support Options")
	public void user_select_the_support_options(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement element = driver.findElement(By.xpath("//a[text()='"+string+"']"));
		Actions f=new Actions(driver);
		
		   JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);  
	       
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);
	       
		f.moveToElement(element).perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='"+string+"']")).click();
		
		Thread.sleep(1000);
		
	}
	
	@When("User Click The {string} button")
	public void user_click_the_button(String string) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);  
	       
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);
	       
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);
	       
	    driver.findElement(By.xpath("//a[text()='"+string+"']")).click();
	    Thread.sleep(1000);
	       
	}
	
	@When("User Select The Description {string} Value Send")
	public void user_select_the_description_value_send(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement element = driver.findElement(By.xpath("//div[@class='fr-element fr-view']"));
		Actions f=new Actions(driver);
		
		   JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);  
	       
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);
	       
		f.moveToElement(element).perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='fr-element fr-view']")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='fr-element fr-view']")).sendKeys(string);
		Thread.sleep(1000);
		
	}
	@When("User Click The {string} button in Ticket Page")
	public void user_click_the_button_in_ticket_page(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement element = driver.findElement(By.xpath("(//button[@type='submit'])[2]"));
		Actions f=new Actions(driver);
		
		   JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);  
	       
	       js.executeScript("window.scrollBy(0,500);");
	       Thread.sleep(1000);
	       
		f.moveToElement(element).perform();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//button[@type='"+string+"'])[2]")).click();
		
		Thread.sleep(1000);

		WebElement element2 = driver.findElement(By.xpath("//div[@id='notice']"));
		String text = element2.getText();
		 String blue = "\u001B[34m";
		System.out.println(blue+" "+text);
		
		Thread.sleep(1000);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
