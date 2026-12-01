package com.ekyc;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Personal_Detail extends BaseClass {
	public static ATUTestRecorder recorder;
	
	@Given("User Launch Url")
	public void user_launch_url() {

		getUrl("https://open.navia.co.in/");

		// getUrl("https://open.navia.co.in/index-navia.php");
	}

	@Before
	public static void beforeStartTestCase() throws Exception {
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder("E:\\Current Project\\Testing_EKYC\\Testing_NT\\EKYC-Video",
				"RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();

	}

	@After
	public static void afterTestCase() throws Exception {

		recorder.stop();

		driver.manage().deleteAllCookies();

	}
	

	@When("User Again Click pan upload or capture button upload a Document")
	public void user_again_click_pan_upload_or_capture_button_upload_a_document()
			throws InterruptedException, AWTException {

		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[@class='btn_upload secongbtn_upload']")).click();
		Thread.sleep(4000);
		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Pan_proof");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Rahul.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(3000);
		WebElement element = driver.findElement(By.xpath("//button[text()='Use Orginal']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(2000);

	}
	
	@When("User Verify The Last {string} Statements")
	public void user_verify_the_last_statements(String string) throws InterruptedException, AWTException {
	    
		switch (string) {
		
		
		case "6 Month":
			
			WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofMinutes(1));
			WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='select2-selection__placeholder'])[1]")));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		       js.executeScript("arguments[0].scrollIntoView();", element2);
			element2.click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//li[@class='select2-results__option'])[1]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//label[@class='btn_upload'])[2]")).click();
			Thread.sleep(4000);
			StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Pan_proof");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s2 = new StringSelection("Rahul.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(3000);
			WebElement element = driver.findElement(By.xpath("//button[text()='Use Orginal']"));

			//JavascriptExecutor js = (JavascriptExecutor) driver;
			Thread.sleep(2000);
			js.executeScript("arguments[0].click();", element);
			Thread.sleep(2000);
			
			
			
			break;
			
           case "3 Month":
			
			WebDriverWait wait11 = new WebDriverWait(driver, java.time.Duration.ofMinutes(1));
			WebElement element21 = wait11.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='select2-selection__placeholder'])[1]")));
			
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
		     //  js1.executeScript("arguments[0].scrollIntoView();", element21);
			element21.click();
			
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//li[@class='select2-results__option'])[1]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//label[@class='btn_upload'])[1]")).click();
			Thread.sleep(4000);
			StringSelection s11 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Pan_proof");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s11, null);

			Robot robot1 = new Robot();
			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_V);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot1.keyPress(KeyEvent.VK_ENTER);
			robot1.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(2000);

			StringSelection s21 = new StringSelection("Rahul.pdf");
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s21, null);

			robot1.keyPress(KeyEvent.VK_CONTROL);
			robot1.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot1.keyRelease(KeyEvent.VK_V);
			robot1.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot1.keyPress(KeyEvent.VK_ENTER);
			robot1.keyRelease(KeyEvent.VK_ENTER);

			Thread.sleep(3000);
			WebElement element1 = driver.findElement(By.xpath("//button[text()='Use Orginal']"));

			//JavascriptExecutor js1 = (JavascriptExecutor) driver;
			Thread.sleep(2000);
			js1.executeScript("arguments[0].click();", element1);
			Thread.sleep(2000);
			
			
			
			break;

		default:
			break;
		}
		
		
	}
	
	@Given("User Click Upload Signature Upload a Signature Document")
	public void user_click_upload_signature_upload_a_signature_document() throws AWTException, InterruptedException {
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div"));
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("window.scrollBy(0,500);");

	       js.executeScript("arguments[0].scrollIntoView(true);", element);
	       
	       js.executeScript("arguments[0].click();", element);
	       Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
		Thread.sleep(2000);

		StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Document");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);

		Robot robot = new Robot();
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		StringSelection s2 = new StringSelection("Signature.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();

		Thread.sleep(2000);
		
		 js.executeScript("window.scrollBy(0,500);");
		 js.executeScript("window.scrollBy(0,500);");
		 js.executeScript("window.scrollBy(0,500);");
		 Thread.sleep(2000);

	}
	
	@When("User Verify The Last Six Month Statement")
	public void user_verify_the_last_six_month_statement() throws InterruptedException {
	   
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		
		try {
			
			WebElement element3 = driver.findElement(By.xpath("//button[@class='addnominee_btn']"));
			
			 JavascriptExecutor js4 = (JavascriptExecutor) driver;
		     //  js.executeScript("window.scrollBy(0,500);");
		       js4.executeScript("arguments[0].scrollIntoView(true);", element3);
			
			WebElement element = driver.findElement(By.xpath("//span[@id='select2-finproof-container']"));
			
			if (element.isDisplayed()) {
				
				//try {
					
					WebElement element2 = driver.findElement(By.xpath("(//button[text()='View'])[1]"));
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].scrollIntoView();", element2);
					Thread.sleep(2000);

					js.executeScript("arguments[0].click();", element2);
				
				
				
				
				for (int i = 1; i <=10; i++) {
					
					js.executeScript("window.scrollBy(0,500);");
					Thread.sleep(1000);
					
				}
				
				Thread.sleep(2000);
				
				WebElement element21 = driver.findElement(By.xpath("(//span[text()='×']//parent::button)[1]"));
				JavascriptExecutor js1 = (JavascriptExecutor) driver;
				js1.executeScript("arguments[0].click();", element21);
				
				Thread.sleep(1000);
				
			} else {
				
				System.err.println("Aggregator Not Working");

			}
			
		} catch (Exception e) {
			
			System.err.println("Last Six Month Statement Not Visiable");
			
		}
		
		
		Thread.sleep(2000);
		
		
	}
	
	
	
	

}
