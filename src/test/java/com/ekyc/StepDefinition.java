package com.ekyc;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Duration;

public class StepDefinition extends BaseClass {
    
    // Setup Implicit Wait for all elements (20 seconds)
    @Before
    public void setupWait() {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
    }

    private boolean proceedWithUpload = false;
    private boolean proceedWithUploadFS = false;



    @When("User Close The Current Window")
    public void user_close_the_current_window() {
        driver.close();
    }

    @Given("User Select The Next button")
    public void user_select_the_next_button() {
        driver.findElement(By.xpath("//input[@name='agree_all']")).click();
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
    }

    @When("User Enter The mobile number {string} and Navigate Page")
    public void user_enter_the_mobile_number_and_navigate_page(String string) throws InterruptedException {
    	
        driver.findElement(By.xpath("(//input[@placeholder='Mobile Number'])[1]")).click();
        driver.findElement(By.xpath("(//input[@placeholder='Mobile Number'])[1]")).sendKeys(string);
        driver.findElement(By.xpath("//button[text()='Get OTP']")).click();

        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

        // Small sleep required for OS/Window handle registration, not covered by Implicit Wait
        Thread.sleep(1000); 

        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

        int size = li1.size();
        System.out.println(size);

        driver.switchTo().window(li1.get(0));
        driver.switchTo().window(li1.get(1));

        driver.get("https://yopmail.com/en/");
        driver.navigate().to("https://yopmail.com/en/");

        WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
        yopMail.sendKeys("naviatestingekyc@yopmail.com");

        driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
        
        Thread.sleep(10000);
        
//        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
//        refresh.click();
        driver.navigate().refresh();
        

        Thread.sleep(4000);
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);

        Thread.sleep(1000);
        WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {

            String text = otp1.getText();

            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); 
            Matcher matcher = pattern.matcher(text);
            int count = 0;
            while (matcher.find()) {
                count++;
                if (count == 2) {
                    otp = matcher.group();
                    break;
                }
                
            }
            
            System.out.println("OTP: " + otp);

            String[] otpDigits = otp.split("");

            driver.switchTo().defaultContent();
            driver.switchTo().window(li1.get(0));

            driver.findElement(By.xpath("(//input[@class='otp-input'])[1]")).sendKeys(otpDigits);
            
        }
            
            else {
            	
            	driver.navigate().refresh();
            	
            	 WebElement otp2 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
            	 if (otp2.isDisplayed()) {
            		 
            		 String text = otp2.getText();

                     String otp = null;
                     Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); 
                     Matcher matcher = pattern.matcher(text);
                     int count = 0;
                     while (matcher.find()) {
                         count++;
                         if (count == 2) {
                             otp = matcher.group();
                             break;
                         } 
            	 }
                     
                     System.out.println("OTP: " + otp);

                     String[] otpDigits = otp.split("");

                     driver.switchTo().defaultContent();
                     driver.switchTo().window(li1.get(0));

                     driver.findElement(By.xpath("(//input[@class='otp-input'])[1]")).sendKeys(otpDigits);
                     
            	 }
                     
                     else {
                    	 
                    	 driver.findElement(By.xpath("(//div[@class='lmfd'])[2]")).click();
                    	 
                    	
                    	 WebElement otp31 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
                    	 if (otp31.isDisplayed()) {
                    		 
                    		 String text = otp31.getText();

                             String otp = null;
                             Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); 
                             Matcher matcher = pattern.matcher(text);
                             int count = 0;
                             while (matcher.find()) {
                                 count++;
                                 if (count == 2) {
                                     otp = matcher.group();
                                     break;
                                 } 
                    	 }
                             
                             System.out.println("OTP: " + otp);

                             String[] otpDigits = otp.split("");

                             driver.switchTo().defaultContent();
                             driver.switchTo().window(li1.get(0));

                             driver.findElement(By.xpath("(//input[@class='otp-input'])[1]")).sendKeys(otpDigits);

                    	 
                    	 
                     }
            	
            
                
                     }
            	 }

            
        
    }

    @When("User enter mobile number {string} and Navigate to Next Page")
    public void user_enter_mobile_number_and_navigate_to_next_page(String string) throws InterruptedException, AWTException {

        WebElement element = driver.findElement(By.xpath("//input[@placeholder='Mobile Number']"));
        element.click();
        element.sendKeys(string);
        
        
        Robot d=new Robot();
        d.keyPress(KeyEvent.VK_ENTER);
        d.keyRelease(KeyEvent.VK_ENTER);
        
        Thread.sleep(3000);

        ((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");

        Thread.sleep(1000); // Required for window handles

        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

        int size = li1.size();
        System.out.println(size);

        driver.switchTo().window(li1.get(0));
        driver.switchTo().window(li1.get(1));

        driver.get("https://yopmail.com/en/");
        driver.navigate().to("https://yopmail.com/en/");

        WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
        yopMail.sendKeys("naviatestingekyc@yopmail.com");

        driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
        
     Thread.sleep(10000);
        
        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
        refresh.click();
        
        Thread.sleep(3000);

        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);

        Thread.sleep(1000);
        
       
        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(120));
        WebElement otp1 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='mail']//child::pre")));
       
       // WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {

            String text = otp1.getText();

            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); 
            Matcher matcher = pattern.matcher(text);
            int count = 0;
            while (matcher.find()) {
                count++;
                if (count == 2) {
                    otp = matcher.group();
                    break;
                }
                
            }
            
            System.out.println("OTP: " + otp);

            String[] otpDigits = otp.split("");

            driver.switchTo().defaultContent();
            driver.switchTo().window(li1.get(0));

            driver.findElement(By.xpath("(//input[@class='otp-input'])[1]")).sendKeys(otpDigits);
            
        }
            
        
        
    
        
    }

    @When("User click Aadhaar Enter Aadhaar number {string} and click next")
    public void user_click_aadhaar_enter_aadhaar_number_and_click_next(String string) {

    	
    	try {
    		
    		 WebElement element = driver.findElement(By.xpath("(//a[contains(text(),'Aadhaar')])[1]"));
    	        Actions a = new Actions(driver);
    	        a.moveToElement(element).perform();
    	        a.doubleClick(element).perform();
    	     

    	        driver.findElement(By.xpath("(//input[contains(@placeholder,'Aadhaar')])[1]")).click();
    	        driver.findElement(By.xpath("(//input[contains(@placeholder,'Aadhaar')])[1]")).sendKeys(string);
    		
    	        driver.findElement(By.xpath("(//button[@id='button'])[1]")).click();
    	        
    	        
		} catch (Exception e) {
			
			 WebElement element = driver.findElement(By.xpath("//button[text()='Other ID']"));
		        Actions a = new Actions(driver);
		        a.moveToElement(element).perform();
		        a.doubleClick(element).perform();
		        
		        WebElement drop = driver.findElement(By.xpath("//select[@id='dropdownmenu']"));
		        Select s=new Select(drop);
		        
		        s.selectByVisibleText("Aadhaar");

		        driver.findElement(By.xpath("//input[@id='validateinput']")).click();
		        driver.findElement(By.xpath("//input[@id='validateinput']")).sendKeys(string);
		        
		        driver.findElement(By.xpath("//input[@id='passwordothers']")).click();
		        driver.findElement(By.xpath("//input[@id='passwordothers']")).sendKeys(string);
		       // driver.findElement(By.xpath("//input[@id='terms_mobile']")).click();
		        
		        driver.findElement(By.xpath("(//button[@type='submit'])[3]")).click();
		        
		}
    	
    	
       

       // driver.findElement(By.xpath("//button[@id='button']")).click();
    }

    @When("User Verify Aadhaar Otp")
    public void user_verify_aadhaar_otp() throws IOException, InterruptedException {
            
           
        
       
        
        WebElement element = driver.findElement(By.xpath("//input[@name='otp']//parent::div"));
        
        if (element.isDisplayed()) {
			
        	 Set<String> windowHandles1 = driver.getWindowHandles();
             ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

             driver.switchTo().window(li1.get(1));

             Thread.sleep(5000);
             
             WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
             refresh.click();
             
             Thread.sleep(5000);
             WebElement refresh1 = driver.findElement(By.xpath("//button[@id='refresh']"));
             refresh1.click();

             
             WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
             driver.switchTo().frame(iframe);

             Thread.sleep(1000);
             try {
     			
     		
             
             WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre[contains(text(),'Aadhaar')]"));
             if (otp1.isDisplayed()) {
                 String text = otp1.getText();

                 String otp = null;
                 Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); 
                 Matcher matcher = pattern.matcher(text);
                 if (matcher.find()) {
                     otp = matcher.group(); 
                 }

                 System.out.println("OTP: " + otp);
                 
                 driver.switchTo().window(li1.get(0));
                 driver.findElement(By.xpath("//input[@placeholder='OTP']")).sendKeys(otp);
                 driver.findElement(By.xpath("(//button[contains(text(),'Submit')])[1]")).click();
             }
             
             else {
            	 
            	 Thread.sleep(3000);
            	 
            	 
            		WebElement jj = driver.findElement(By.xpath("//button[@id='refresh']"));
                    jj.click();
                    
                    WebElement otp2 = driver.findElement(By.xpath("//div[@id='mail']//child::pre[contains(text(),'Aadhaar')]"));
                	 if (otp2.isDisplayed()) {
                		 
                		 String text = otp2.getText();

                         String otp = null;
                         Pattern pattern = Pattern.compile("\\b\\d{6}\\b"); 
                         Matcher matcher = pattern.matcher(text);
                         if (matcher.find()) {
                             otp = matcher.group(); 
                         }

                         System.out.println("OTP: " + otp);
                         
                         driver.switchTo().window(li1.get(0));
                         driver.findElement(By.xpath("//input[@placeholder='OTP']")).sendKeys(otp);
                         driver.findElement(By.xpath("(//button[contains(text(),'Submit')])[1]")).click();
                    
             }
             
             }
             
             } catch (Exception e) {
     		
             	
             	
             	 }
                 
    
             	 	
   
       
            
        }      
    }

    @When("User Verify Security pin {string}")
    public void user_verify_security_pin(String string) throws InterruptedException, AWTException {

        
        driver.findElement(By.xpath("//div[@class='aadhar-input']//child::input[@class='form-control']")).click();
        driver.findElement(By.xpath("//div[@class='aadhar-input']//child::input[@class='form-control']")).sendKeys(string);
       // driver.findElement(By.xpath("//input[@id='terms_mobile']")).click();
        
        driver.findElement(By.xpath("(//button[contains(text(),'Submit')])[1]")).click();
        
        

       
    }

    @When("User enter Pan Card no {string} and click Next")
    public void user_enter_pan_card_no_and_click_next(String string) {

        driver.findElement(By.xpath("//input[@id='panno']")).click();
        driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);

        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Next')]//child::img"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
           js.executeScript("arguments[0].click();", element);
    }

    @When("User click Bank Details Manually")
    public void user_click_bank_details_manually() throws InterruptedException, AWTException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");
        js.executeScript("window.scrollBy(0,500);");

        WebElement element = driver.findElement(By.xpath("//a[@data-key='manual']"));
        Actions s=new Actions(driver);
        s.doubleClick(element).perform();
        js.executeScript("window.scrollBy(0,500);");
        js.executeScript("window.scrollBy(0,500);");
    }

    @When("User enter Bank Account Number {string} and IFSC Code {string} and click Verify & Proceed")
    public void user_enter_bank_account_number_and_ifsc_code_and_click_verify_proceed(String string, String string2)
            throws AWTException, InterruptedException {

        driver.findElement(By.xpath("//input[@id='bankacno']")).click();
        driver.findElement(By.xpath("//input[@id='bankacno']")).sendKeys(string);

        driver.findElement(By.xpath("//input[@id='bankifsc']")).click();
        driver.findElement(By.xpath("//input[@id='bankifsc']")).sendKeys(string2);
    }

    @When("User enter Bank MICR {string} and Bank Pincode {string} and click Verify & Proceed")
    public void user_enter_bank_micr_and_bank_pincode_and_click_verify_proceed(String string, String string2)
            throws AWTException, InterruptedException {

        driver.findElement(By.xpath("//input[@name='bankmicr']")).click();
        driver.findElement(By.xpath("//input[@name='bankmicr']")).sendKeys(string);

        driver.findElement(By.xpath("//input[@name='bankpincode']")).click();
        driver.findElement(By.xpath("//input[@name='bankpincode']")).sendKeys(string2);

        Set<String> windowHandles = driver.getWindowHandles();
        ArrayList<String> tabs = new ArrayList<>(windowHandles);

        driver.switchTo().window(tabs.get(1));
        driver.close();

        driver.switchTo().window(tabs.get(0));
        
        WebElement element = driver.findElement(By.xpath("//button[text()='Verify & Proceed ']"));
        Actions ac = new Actions(driver);
        ac.moveToElement(element).perform();
        driver.findElement(By.xpath("//button[text()='Verify & Proceed ']")).click();

        WebElement element2 = driver.findElement(By.xpath("//div[@class='nomii-btn']"));
        if (element2.isDisplayed()) {
            driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
        }
    }

    @When("User Click The Verify and Proceed button")
    public void user_click_the_verify_and_proceed_button() {
        
        try {
            WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Verify & Proceed')]"));
            Actions ac = new Actions(driver);
            ac.moveToElement(element).perform();
            driver.findElement(By.xpath("//button[contains(text(),'Verify & Proceed')]")).click();

            WebElement element2 = driver.findElement(By.xpath("//div[@class='nomii-btn']"));
            if (element2.isDisplayed()) {
                WebElement element3 = driver.findElement(By.xpath("//a[text()='Proceed Anyway']"));
                element3.click();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    @When("User Click The Continue button")
    public void user_click_the_continue_button() {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Continue >>']")));
        element.click();
    }

    @When("User Click The Account Aggregator {string} button")
    public void user_click_the_account_aggregator_button(String string) throws InterruptedException, AWTException {
        Actions action = new Actions(driver);
        Robot s=new Robot();
        
        s.keyPress(KeyEvent.VK_DOWN);
        s.keyRelease(KeyEvent.VK_DOWN);
        s.keyPress(KeyEvent.VK_DOWN);
        s.keyRelease(KeyEvent.VK_DOWN);
        s.keyPress(KeyEvent.VK_DOWN);
        s.keyRelease(KeyEvent.VK_DOWN);

        WebElement data = driver.findElement(By.xpath("//a[text()='Proceed']"));
        action.moveToElement(data).perform();
        driver.findElement(By.xpath("//a[text()='Proceed']")).click();
    }

    @When("User Click The {string} Mail Id")
	public void user_click_the_mail_id(String string) throws InterruptedException {
		
		try {
			
			WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Account Aggregator')]//following-sibling::a")));
			
			element2.click();
			System.err.println("Aggregator Not Working");
			
			}catch (Exception e) {
				String blue = "\u001B[34m";
				System.out.println(blue+"Aggregator Its Working Fine");
			}
		
		//WebElement element2 = driver.findElement(By.xpath("//div[@class='aggr_cunt']"));

		driver.findElement(By.xpath("//input[@id='email']")).click();

		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(string);


		driver.findElement(By.xpath("//button[text()='Verify Email']")).click();
		Thread.sleep(1000);

//		WebElement element = driver.findElement(By.xpath("(//a[text()='Okay'])[1]"));
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		Thread.sleep(2000);
//		js.executeScript("arguments[0].click();", element);
//		Thread.sleep(3000);

		Set<String> windowHandles1 = driver.getWindowHandles();
		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

		driver.switchTo().window(li1.get(1));

		// driver.get("https://yopmail.com/en/");

		driver.navigate().to("https://yopmail.com/en/");

		WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
		 JavascriptExecutor js = (JavascriptExecutor) driver;
	       js.executeScript("arguments[0].scrollIntoView();", yopMail);
		yopMail.sendKeys(string);

		
		WebElement element = driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']"));
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(18000);

		WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
		refresh.click();

		WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));

		driver.switchTo().frame(iframe);

		Thread.sleep(2000);
		WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(120));

		// Wait until an element is visible
		WebElement otp1 = wait1
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='mail']")));

		//WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']"));
		if (otp1.isDisplayed()) {

			String text = otp1.getText();
			//System.err.println(text);

			// Directly capture the first occurrence of a 6-digit number
			String otp = null;
			Pattern pattern = Pattern.compile("\\b\\d{4}\\b"); // Matches six consecutive digits
			Matcher matcher = pattern.matcher(text);
			if (matcher.find()) {
				otp = matcher.group(); // Capture the first match
			}

			System.out.println("OTP: " + otp);

			//driver.close();

			driver.switchTo().window(li1.get(0));


			driver.findElement(By.xpath("//input[@name='emailOtp']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//input[@name='emailOtp']")).sendKeys(otp);
			Thread.sleep(3000);

			driver.findElement(By.xpath("(//button[text()='Verify'])[2]")).click();


			try {
				
				WebDriverWait wait11 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
				WebElement element2 = wait11.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Account Aggregator')]//following-sibling::a")));
				
				element2.click();
				System.err.println("Aggregator Not Working");
				
				
				}catch (Exception e) {
					String blue = "\u001B[34m";
					System.out.println(blue+"Aggregator Its Working Fine");
				}
			//driver.findElement(By.xpath("//button[@id='submitform']")).click();
			
			
			

		}
	}
    @When("User enter mail id {string} and navigate to gmail and get the otp and back to contact details verify the otp")
    public void user_enter_mail_id_and_navigate_to_gmail_and_get_the_otp_and_back_to_contact_details_verify_the_otp(
            String string) throws InterruptedException {

        WebElement element = driver.findElement(By.xpath("//div[@class='nomi-img']"));

        if (element.isDisplayed()) {
            driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
            driver.findElement(By.xpath("//a[text()='Proceed']")).click();

            WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));

            if (element2.isDisplayed()) {
                driver.findElement(By.xpath("//button[text()='OK']")).click();

                Set<String> windowHandles1 = driver.getWindowHandles();
                ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

                driver.switchTo().window(li1.get(1));
                driver.get("https://yopmail.com/en/");
                driver.navigate().to("https://yopmail.com/en/");

                WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
                yopMail.sendKeys("naviatestingmonicka@yopmail.com");

                driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
                driver.navigate().refresh();

                WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
                refresh.click();

                WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                driver.switchTo().frame(element4);
                driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();
                driver.switchTo().defaultContent();

                WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                driver.switchTo().frame(iframe);
                
                WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
                String text = element33.getText();
                System.out.println(text);

                if (text.contains("OTP to verify your Mobile Number")) {
                    WebElement element3 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element3.getText();
                    System.out.println("The OTP Message is " + text2);

                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);

                    if (matcher.find()) {
                        otp = matcher.group();
                    }

                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));

                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);

                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));

                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                } else {
                    driver.switchTo().defaultContent();
                    WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                    driver.switchTo().frame(element5);
                    driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();
                    driver.switchTo().defaultContent();
                    
                    WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                    driver.switchTo().frame(iframe2);
                    WebElement element6 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element6.getText();
                    System.out.println("The OTP Message is " + text2);
                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);
                    if (matcher.find()) {
                        otp = matcher.group();
                    }
                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));
                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);
                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                }

                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("window.scrollBy(0, 500);");
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                js.executeScript("document.body.style.zoom='0.5'");
                WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                driver.findElement(By.xpath("//button[text()='Accept']")).click();
            }
        }

        Actions action = new Actions(driver);
        WebElement data = driver.findElement(By.xpath("//a[text()='Proceed']"));
        action.moveToElement(data).perform();
        driver.findElement(By.xpath("//a[text()='Proceed']")).click();
        driver.findElement(By.xpath("//button[text()=' Send OTP ']")).click();
        
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
        refresh.click();
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);
        WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {
            String text = otp1.getText();
            System.err.println(text);
            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                otp = matcher.group();
            }
            System.out.println("OTP: " + otp);
            driver.switchTo().window(li1.get(0));
            driver.findElement(By.xpath("(//input[@autocomplete='new-password'])[1]")).click();
            driver.findElement(By.xpath("(//input[@autocomplete='new-password'])[1]")).sendKeys(otp);
            driver.findElement(By.xpath("//button[text()=' Login ']")).click();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, 500);");
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            driver.findElement(By.xpath("//div[text()=' Approve ']")).click();
            driver.findElement(By.xpath("//button[text()='Confirm']")).click();
            driver.findElement(By.xpath("//input[@id='email']")).click();
            driver.findElement(By.xpath("//input[@id='email']")).sendKeys(string);
            driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
            
            Set<String> windowHandles2 = driver.getWindowHandles();
            ArrayList<String> li2 = new ArrayList<String>(windowHandles2);
            driver.switchTo().window(li2.get(1));
            driver.navigate().to("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");
            driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");
            driver.findElement(By.xpath("//span[text()='Next']")).click();
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
            driver.findElement(By.xpath("//span[text()='Next']")).click();
            
            WebElement otp11 = driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
            String text1 = otp11.getText();
            System.err.println(text1);
            String otp111 = null;
            Pattern pattern1 = Pattern.compile("\\b\\d{4}\\b");
            Matcher matcher1 = pattern.matcher(text1);
            if (matcher1.find()) {
                otp111 = matcher1.group();
            }
            System.out.println("OTP: " + otp1);
            String[] otpDigits = otp111.split("");
            String digit1 = otpDigits[0];
            String digit2 = otpDigits[1];
            String digit3 = otpDigits[2];
            String digit4 = otpDigits[3];
            System.out.println("Digit 1: " + digit1);
            System.out.println("Digit 2: " + digit2);
            System.out.println("Digit 3: " + digit3);
            System.out.println("Digit 4: " + digit4);
            driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]")).click();
            driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();
            driver.switchTo().defaultContent();
            driver.switchTo().window(li1.get(0));
            driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
            driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigits);
            driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
            WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));
            if (element2.isDisplayed()) {
                driver.findElement(By.xpath("//a[@class='ok_btn']")).click();
            } else {
                System.out.println("No Account Aggregator Pop up Showing");
            }
        }
    }

    @When("User Select Marital Status {string} and Spouse Name is not visible")
    public void user_select_marital_status_and_spouse_name_is_not_visible(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
        WebElement element = driver.findElement(By.xpath("//label[@class='lab flab comm_label rcc']"));
        if (element.isDisplayed()) {
            System.out.println("Spouse name not Removed");
        } else {
            System.out.println("Spouse name is Removed");
        }
    }

    @When("User Again Select Marital Status {string}")
    public void user_again_select_marital_status(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
    }

    @When("User enter Mother name {string}")
    public void user_enter_mother_name(String string) {
        driver.findElement(By.xpath("//input[@name='mfname']")).click();
        driver.findElement(By.xpath("//input[@name='mfname']")).sendKeys(string);
    }

    @When("User enter Father name\\/Husband name {string}")
    public void user_enter_father_name_husband_name(String string) {
        driver.findElement(By.xpath("//input[@name='ffname']")).click();
        driver.findElement(By.xpath("//input[@name='ffname']")).sendKeys(string);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");
    }

    @When("User Select Eductional Qualification {string}")
    public void user_select_eductional_qualification(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
    }

    @When("User Select Occupation {string}")
    public void user_select_occupation(String string) {
        driver.findElement(By.xpath("//label[text()='" + string + "']//parent::div")).click();
    }

    @When("User Select Annual Income {string}")
    public void user_select_annual_income(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
    }

    @When("User Select Experienced in Stock Market {string}")
    public void user_select_experienced_in_stock_market(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
    }

    @When("User Select Source of Income {string}")
    public void user_select_source_of_income(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");
    }

    @When("User Select Nationality {string}")
    public void user_select_nationality(String string) {
        driver.findElement(By.xpath("//input[@id='" + string + "']")).click();
    }

    @When("User Select Country of Birth {string}")
    public void user_select_country_of_birth(String string) {
        driver.findElement(By.xpath("//select[@id='cob']")).click();
        WebElement element = driver.findElement(By.xpath("//select[@id='cob']"));
        Select s = new Select(element);
        s.selectByValue(string);
    }

    @When("User Click Country of tax other than India")
    public void user_click_country_of_tax_other_than_india() {
        driver.findElement(By.xpath("//input[@name='taxoindia']//parent::div")).click();
    }

    @When("User Select Country {string}")
    public void user_select_country(String string) {
        driver.findElement(By.xpath("//span[@id='select2-country2-container']")).click();
        driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
    }

    @When("User Select Tax Identification Number {string}")
    public void user_select_tax_identification_number(String string) {
        driver.findElement(By.xpath("//input[@id='tax_no']")).clear();
        driver.findElement(By.xpath("//input[@id='tax_no']")).sendKeys(string);
    }

    @When("User Uncheck all Textbox and click Next")
    public void user_uncheck_all_textbox_and_click_next() {
        driver.findElement(By.xpath("//input[@id='lang']")).click();
        driver.findElement(By.xpath("//input[@id='lang2']")).click();
        driver.findElement(By.xpath("//input[@id='lang1']")).click();
        driver.findElement(By.xpath("//input[@id='lang']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
    }

    @When("User Again Click Country of tax other than India ? and click next")
    public void user_again_click_country_of_tax_other_than_india_and_click_next() {
        driver.findElement(By.xpath("//input[@name='taxoindia']//parent::div")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
    }

    @When("User Click all the check box")
    public void user_click_all_the_check_box() {
        driver.findElement(By.xpath("//input[@name='agree_all']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
    }

    @When("User Click Bank Proof, Select {string} and Click upload or capture button")
    public void user_click_bank_proof_select_and_click_upload_or_capture_button(String string)
            throws InterruptedException, AWTException {

        WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
        String text = element2.getText();
        System.out.println(text);

        if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
            System.out.println("6 months Statement Fetched automatically");
        } else {
            driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[@class='select2-selection__arrow']")).click();
            driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
            driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();
            
            // Robot class needs delays
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User upload more than Three Mb File , Verify the Popup")
    public void user_upload_more_than_three_mb_file_verify_the_popup() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();
        
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        StringSelection s2 = new StringSelection("100MB-TESTFILE.ORG");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        driver.findElement(By.xpath("(//a[text()='Okay'])[6]")).click();
    }

    @When("User Again Click upload or capture button for Bank Proof Upload a Document")
    public void user_again_click_upload_or_capture_button_for_bank_proof_upload_a_document()
            throws InterruptedException, AWTException {

        driver.findElement(By.xpath("//input[@name='bankimg']//parent::label")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @When("User Upload Pan Card Two Page and Verify Pan PDF must be single page POP up")
    public void user_upload_pan_card_two_page_and_verify_pan_pdf_must_be_single_page_pop_up()
            throws InterruptedException, AWTException {

        driver.findElement(By.xpath("//label[@class='btn_upload secongbtn_upload']")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        StringSelection s2 = new StringSelection("Pan_Negative");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        driver.findElement(By.xpath("(//a[text()='Okay'])[6]")).click();
    }

    @When("User Click Upload Signature Upload a Signature Document More than Three Mb")
    public void user_click_upload_signature_upload_a_signature_document_more_than_three_mb()
            throws AWTException, InterruptedException {
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);

        driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
        driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
        driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();

        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Negative");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        StringSelection s2 = new StringSelection("Signature_Negative_Image");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
    }

    @When("User Cancel the Signature and again click a upload Signature")
    public void user_cancel_the_signature_and_again_click_a_upload_signature()
            throws InterruptedException, AWTException {
        
        driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);

        driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
        WebElement canvas = driver.findElement(By.xpath("//canvas[@id='sigCanvas']//following-sibling::input"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String script = "var canvas = arguments[0];" + "var ctx = canvas.getContext('2d');" + "ctx.beginPath();"
                + "ctx.moveTo(50, 50);" + 
                "ctx.lineTo(60, 100);" + "ctx.lineTo(70, 50);" + 
                "ctx.moveTo(80, 60);" + "ctx.arc(90, 60, 10, 0, Math.PI * 2);" + 
                "ctx.moveTo(110, 50);" + "ctx.lineTo(110, 100);" + "ctx.lineTo(130, 50);" + "ctx.lineTo(130, 100);" + 
                "ctx.stroke();" + "ctx.closePath();";
        js.executeScript(script, canvas);
    }

    @When("User draw a Signature and click Submit")
    public void user_draw_a_signature_and_click_submit() throws InterruptedException {
        driver.findElement(By.xpath("//button[@id='sig-submitBtn']")).click();
    }

    @When("User Click Tick to enable the derivative segments")
    public void user_click_tick_to_enable_the_derivative_segments() {
        driver.findElement(By.xpath("//div[@id='derivatives_div']")).click();
    }

    @When("User Click {string}")
    public void user_click(String string) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        for (int i = 0; i <= 10; i++) {
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyRelease(KeyEvent.VK_DOWN);
        }
        driver.findElement(By.xpath("//label[text()='" + string + "']//parent::div")).click();
    }

    @Given("User Select The {string} Financial Statement")
    public void user_select_the_financial_statement(String string) throws InterruptedException, AWTException {
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        driver.findElement(By.xpath("(//span[@class='selection'])[1]")).click();
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        driver.findElement(By.xpath("//label[@class='btn_upload']")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Kanniappan\\Desktop\\Ekyc\\Document");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        StringSelection s2 = new StringSelection("Monicka bank proof");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @When("User Select Financial Statements {string}")
    public void user_select_financial_statements(String string) throws InterruptedException, AWTException {
        for (int i = 0; i <= 10; i++) {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyRelease(KeyEvent.VK_DOWN);
        }
        WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-finproof-container']"));
        String text = element2.getText();
        System.out.println(text);
        if (text.contains("6 Month Bank Statement ( Jun2024 - Dec2024 )")) {
            System.out.println("6 month Bank Statement Fetched");
        } else {
            driver.findElement(By.xpath("//select[@id='finproof']//parent::div")).click();
            WebElement element = driver.findElement(By.xpath("//select[@id='finproof']"));
            Select s = new Select(element);
            s.selectByVisibleText(string);
            driver.findElement(By.xpath("(//label[@class='btn_upload'])[2]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Positive");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Last_Three_Months_Bank_Statement_Positive");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User click next")
    public void user_click_next() throws AWTException, InterruptedException {
        Robot robot = new Robot();
        for (int i = 0; i <= 5; i++) {
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyRelease(KeyEvent.VK_DOWN);
        }
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
        driver.findElement(By.xpath("//a[text()='Agree']")).click();
    }

    @Given("User Click The {string} button")
    public void user_click_the_button(String string) throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        driver.findElement(By.xpath("//a[text()='" + string + "']")).click();
        driver.findElement(By.xpath("//a[contains(text(),'Proceed without Nominees')]")).click();
        driver.findElement(By.xpath("//input[@name='cameraConsent']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Accept')]")).click();
    }

    @When("User click Proceed without Nominees")
    public void user_click_proceed_without_nominees() throws InterruptedException {
        driver.findElement(By.xpath("//a[text()='Proceed without Nominees']")).click();
    }

    @When("User Allow Cameras Access and proceed to esign")
    public void user_allow_cameras_access_and_proceed_to_esign() throws InterruptedException, AWTException {
        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofMinutes(4));
        WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='View Unsigned KYC PDF']")));
        Actions f=new Actions(driver);
        f.click(element2).perform();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        
        Set<String> windowHandles = driver.getWindowHandles();
        ArrayList<String> tabs = new ArrayList<>(windowHandles);
        driver.switchTo().window(tabs.get(3));
       
       for (int i = 1; i <=50; i++) {
            Robot robot=new Robot();
            robot.keyPress(KeyEvent.VK_RIGHT);
            robot.keyRelease(KeyEvent.VK_RIGHT);
        }
       driver.close();
       driver.switchTo().window(tabs.get(0));
    }
    
    
    @When("User Allow Cameras Access and proceed to esigns")
    public void user_allow_cameras_access_and_proceed_to_esigns() throws InterruptedException, AWTException {
        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofMinutes(6));
        WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='View Unsigned KYC PDF']")));
        Actions f=new Actions(driver);
        f.click(element2).perform();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        
        Set<String> windowHandles = driver.getWindowHandles();
        ArrayList<String> tabs = new ArrayList<>(windowHandles);
        driver.switchTo().window(tabs.get(2));
       
        Thread.sleep(1000);
       for (int i = 1; i <=50; i++) {
            Robot robot=new Robot();
            robot.keyPress(KeyEvent.VK_RIGHT);
            robot.keyRelease(KeyEvent.VK_RIGHT);
            Thread.sleep(500);
        }
       
       Thread.sleep(1000);
       driver.close();
       driver.switchTo().window(tabs.get(0));
       Thread.sleep(1000);
       
    }
    
    @When("User Verify The Last three Month Statement")
    public void user_verify_the_last_three_month_statement() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        try {
            WebElement element = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
            if (element.isDisplayed()) {
                WebElement element2 = driver.findElement(By.xpath("(//button[text()='View'])[1]"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", element2);
                js.executeScript("arguments[0].click();", element2);
                for (int i = 1; i <=10; i++) {
                    js.executeScript("window.scrollBy(0,500);");
                }
                driver.findElement(By.xpath("(//span[text()='×']//parent::button)[1]")).click();
            } else {
                System.err.println("Aggregator Not Working");
            }
        } catch (Exception e) {
            System.err.println("Last three Month Statement Not Visiable");
        }
    }
    
    @When("User Verify The Esign Pages")
    public void user_verify_the_esign_pages() throws InterruptedException, AWTException {
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        
        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'VIEW DOCUMENT')]"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
        js.executeScript("arguments[0].click();", element);
        
        
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> tabs1 = new ArrayList<>(windowHandles1);
        int size = tabs1.size();
        int size1 = size-1;
        driver.switchTo().window(tabs1.get(size1));
       
        Thread.sleep(2000);
       for (int i = 1; i <=50; i++) {
            Robot robot=new Robot();
            robot.keyPress(KeyEvent.VK_RIGHT);
            robot.keyRelease(KeyEvent.VK_RIGHT);
            Thread.sleep(500);
        }
       Thread.sleep(2000);
       driver.close();
       driver.switchTo().window(tabs1.get(0));
       
       WebElement element2 = driver.findElement(By.xpath("//a[contains(text(),'SHARE FEEDBACK')]"));
       JavascriptExecutor js2 = (JavascriptExecutor) driver;
        js2.executeScript("arguments[0].scrollIntoView();", element2);
        js2.executeScript("arguments[0].click();", element2);
        Set<String> windowHandles2 = driver.getWindowHandles();
        ArrayList<String> tabs2 = new ArrayList<>(windowHandles2);
        int size4 = tabs2.size();
        int size2 = size4-1;
        driver.switchTo().window(tabs2.get(size2));
        Thread.sleep(3000);
        driver.close();
         driver.switchTo().window(tabs2.get(0));
         
         Thread.sleep(3000);
         WebElement element3 = driver.findElement(By.xpath("//a[contains(text(),'INSTALL APP')]"));
       JavascriptExecutor js3 = (JavascriptExecutor) driver;
        js3.executeScript("arguments[0].scrollIntoView();", element3);
        js3.executeScript("arguments[0].click();", element3);
        Set<String> windowHandles4 = driver.getWindowHandles();
        ArrayList<String> tabs4 = new ArrayList<>(windowHandles4);
        int size6 = tabs4.size();
        int size3 = size6-1;
        driver.switchTo().window(tabs4.get(size3));
        Thread.sleep(3000);
        driver.close();
         driver.switchTo().window(tabs4.get(0));
         Thread.sleep(1000);
    }

    @When("User Click Proceed to Esign")
    public void user_click_proceed_to_esign() throws InterruptedException {
        WebElement element1 = driver.findElement(By.xpath("//input[@name='digiosubmit']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element1);
        js.executeScript("arguments[0].click();", element1);
    }

    @When("User Click the Checkbox and enter VID\\/Aadhaar number {string} and click send otp")
    public void user_click_the_checkbox_and_enter_vid_aadhaar_number_and_click_send_otp(String string)
            throws AWTException, InterruptedException {
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        driver.findElement(By.xpath("//input[@id='vid']")).click();
        driver.findElement(By.xpath("//input[@id='vid']")).sendKeys(string);
        driver.findElement(By.xpath("//button[@ng-show='!otpSent || countExceed || !chkvalue']")).click();
    }

    @When("User Verify the OTP")
    public void user_verify_the_otp() throws InterruptedException {
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        int size = li1.size();
        System.out.println(size);
        driver.switchTo().window(li1.get(1));
        driver.get("https://yopmail.com/en/");
        driver.navigate().to("https://yopmail.com/en/");
        WebElement yopMail = driver.findElement(By.xpath("//input[@placeholder='Enter your inbox here']"));
        yopMail.sendKeys("naviatestingekyc@yopmail.com");
        driver.findElement(By.xpath("//i[@class='material-icons-outlined f36']")).click();
        
        Thread.sleep(15000);
        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
        refresh.click();
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);
        Thread.sleep(2000);
        WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {
            String text = otp1.getText();
            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                otp = matcher.group();
            }
            System.out.println("OTP: " + otp);
            driver.switchTo().window(li1.get(0));
            driver.findElement(By.xpath("//input[@id='otpInput']")).sendKeys(otp);
            driver.findElement(By.xpath("//button[@ng-click='otpVerify()']")).click();
        }
    }

    @Then("Verify the Please enter valid mobile number error popup")
    public void verify_the_please_enter_valid_mobile_number_error_popup() {
        WebElement element = driver.findElement(By.xpath("//label[@class='form-error is-visible']"));
        String text = element.getText();
        System.out.println(text);
        if (text.equalsIgnoreCase("Please enter valid mobile number.")) {
            System.err.println("Verified Enter Valid mobile number Popup shown");
        } else {
            System.err.println("Verified Enter Valid mobile number Popup not shown");
        }
    }

    @Then("Verify the Please enter mobile number error popup")
    public void verify_the_please_enter_mobile_number_error_popup() {
        WebElement element = driver.findElement(By.xpath("//label[@class='form-error is-visible']"));
        String text = element.getText();
        System.out.println(text);
        if (text.equalsIgnoreCase("Please enter mobile number.")) {
            System.err.println("Verified Enter mobile number Popup shown");
        } else {
            System.err.println("Verified Enter mobile number Popup Not shown");
        }
    }

    @Then("Verify the Already Linked Account Popup")
    public void verify_the_already_linked_account_popup() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']"));
        String attribute = element.getAttribute("aria-hidden");
        System.out.println(attribute);
        if (element.isDisplayed()) {
            System.out.println("Verifed Popup Displayed");
        } else {
            System.out.println("Verifed Popup Not Displayed");
        }
        driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
    }

    @When("User enter mobile number {string} and Navigate")
    public void user_enter_mobile_number_and_navigate(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Mobile Number']")).sendKeys(string);
        driver.findElement(By.xpath("//button[@name='submitform']")).click();
    }

    @When("User Invalid Otp {string}")
    public void user_invalid_otp(String string) throws InterruptedException {
        driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
        driver.findElement(By.xpath("//button[text()='Continue ']")).click();
        driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).clear();
        driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
        WebElement element = driver.findElement(By.xpath("//div[@style='color: red;']"));
        String text = element.getText();
        System.out.println(text);
        driver.findElement(By.xpath("//button[text()='Continue ']")).click();
        driver.findElement(By.xpath("(//input[@placeholder='Enter OTP'])[1]")).sendKeys(string);
        WebElement element1 = driver.findElement(By.xpath("//div[@style='color: red;']"));
        String text1 = element1.getText();
        System.out.println(text1);
        driver.findElement(By.xpath("//button[text()='Continue ']")).click();
        WebElement element12 = driver.findElement(By.xpath("//div[@style='color: red;']"));
        String text12 = element12.getText();
    }

    @Then("User Click the T&C button and will come back again")
    public void user_click_the_t_c_button_and_will_come_back_again() throws InterruptedException {
        driver.findElement(By.xpath("//div[@class='nbtmcntsec']//descendant::a")).click();
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        driver.close();
        driver.switchTo().window(li1.get(0));
    }

    @When("Click Continue for All")
    public void click_continue_for_all() throws InterruptedException {
        driver.findElement(By.xpath("//input[@value='Continue >>']//parent::form")).click();
    }

    @When("User Enter Mobile Number in Enter Your Registered Mobile Number Field {string}")
    public void user_enter_mobile_number_in_enter_your_registered_mobile_number_field(String string)
            throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys(string);
        driver.findElement(By.xpath("//button[@id='button']")).click();
    }

    @When("User Select one to sign in")
    public void user_select_one_to_sign_in() throws InterruptedException {
        driver.findElement(By.xpath("(//input[@name='mutli_user'])")).click();
    }

    @When("User Enter Six Digit Security PIN {string}")
    public void user_enter_six_digit_security_pin(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys(string);
    }

    @When("User Click Signin button")
    public void user_click_signin_button() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//button[@id='button']")).click();
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
        refresh.click();
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);
        WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {
            String text = otp1.getText();
            System.err.println(text);
            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                otp = matcher.group();
            }
            System.out.println("OTP: " + otp);
            driver.switchTo().window(li1.get(0));
            driver.findElement(By.xpath("//input[@placeholder='OTP']")).sendKeys(otp);
            driver.findElement(By.xpath("//button[@id='otp_button']")).click();
            for (int i = 0; i <= 7; i++) {
                Robot r = new Robot();
                r.keyPress(KeyEvent.VK_DOWN);
                r.keyRelease(KeyEvent.VK_DOWN);
            }
            driver.findElement(By.xpath("//input[@value='Allow']")).click();
        }
    }

    @When("User click Username for Digi Verification")
    public void user_click_username_for_digi_verification() throws InterruptedException {
        driver.findElement(By.xpath("//a[@id='pills-profile-tab']")).click();
    }

    @When("User Enter Username {string}")
    public void user_enter_username(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys(string);
    }

    @When("User enter Already Exist Pan Number {string}")
    public void user_enter_already_exist_pan_number(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='panno']")).click();
        driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);
    }

    @Then("Verify the Popup")
    public void verify_the_popup() throws InterruptedException {
        driver.findElement(By.xpath("//a[@id='submitform']")).click();
        WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']"));
        if (element.isDisplayed()) {
            System.out.println("Its Displayed");
            WebElement element2 = driver.findElement(By.xpath("//p[@id='content_alert']"));
            System.err.println(element2.getText());
            driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
            driver.navigate().back();
        } else {
            System.out.println("Not Popup Showing");
        }
    }

    @When("User Click Aadhar Verified Successfully \\(Click Here) button")
    public void user_click_aadhar_verified_successfully_click_here_button() {
        driver.findElement(By.xpath("//a[@data-open='aadhar_verify_pop']")).click();
        WebElement element = driver.findElement(By.xpath("//div[@id='aadhar_verify_pop']"));
        if (element.isDisplayed()) {
            System.out.println("Its Displayed");
            driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
        } else {
            System.out.println("Its not displayed");
        }
    }

    @When("User enter invalid Pan Number {string}")
    public void user_enter_invalid_pan_number(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='panno']")).clear();
        driver.findElement(By.xpath("//input[@id='panno']")).sendKeys(string);
    }

    @Then("Verify the Invalid Popup")
    public void verify_the_invalid_popup() throws InterruptedException {
        driver.findElement(By.xpath("//a[@id='submitform']")).click();
        WebElement element = driver.findElement(By.xpath("//p[contains(text(),'Oops')]"));
        String text = element.getText();
        System.out.println(text);
        driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
        WebElement element2 = driver.findElement(By.xpath("//div[@id='popmodel']//descendant::p"));
        String text2 = element2.getText();
        if (text2.contains("Please enter valid pan number")) {
            System.out.println("Please enter valid pan number pop up displayed");
        } else {
            System.out.println("Please enter valid pan number pop up is not displayed");
        }
    }

    @When("User click next for Pan verification")
    public void user_click_next_for_pan_verification() {
        driver.findElement(By.xpath("//a[@id='submitform']")).click();
    }

    @Then("User Leave Empty Space in Enter your Pan No Field Click Next and Verify the Enter pan number Popup")
    public void user_leave_empty_space_in_enter_your_pan_no_field_click_next_and_verify_the_enter_pan_number_popup()
            throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='panno']")).clear();
        WebElement element = driver.findElement(By.xpath("//span[text()='Enter pan number']"));
        String text = element.getText();
        if (text.contains("pan number")) {
            System.out.println("Verifed the Popup If Your didn't enter pan number ");
        } else {
            System.out.println("Verifed the Popup is not Displayed If Your didn't enter pan number ");
        }
    }

    @When("User Scan the QR Code")
    public void user_scan_the_qr_code() throws InterruptedException {
    }

    @Then("Verify Get all the Data")
    public void verify_get_all_the_data() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//input[@id='bankacno']"));
        String domAttribute = element.getAttribute("value");
        System.out.println("The entered Bank Account Number is " + domAttribute);
        WebElement element1 = driver.findElement(By.xpath("//input[@id='bankifsc']"));
        String domAttribute1 = element1.getAttribute("value");
        System.out.println("The entered IFSC Code is " + domAttribute1);
        WebElement element2 = driver.findElement(By.xpath("//input[@id='bankmicr']"));
        String domAttribute2 = element2.getAttribute("value");
        System.out.println("The entered Bank MICR  is " + domAttribute2);
        WebElement element3 = driver.findElement(By.xpath("//input[@id='bankname']"));
        String domAttribute3 = element3.getAttribute("value");
        System.out.println("The entered Bank Name  is " + domAttribute3);
    }

    @Then("User Click Enter Bank details Manually")
    public void user_click_enter_bank_details_manually() throws InterruptedException {
        driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_out']")).click();
    }

    @Then("Verify the Bank Verification Mandatory Field is Blank")
    public void verify_the_bank_verification_mandatory_field_is_blank() throws InterruptedException {
        driver.findElement(By.xpath("//button[text()='Verify & Proceed ']")).click();
        driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
    }

    @When("User Click Enter Bank Details Manually line button")
    public void user_click_enter_bank_details_manually_line_button() throws InterruptedException {
        driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_in']")).click();
    }

    @When("User enter Bank Account Number {string}")
    public void user_enter_bank_account_number(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='bankacno']")).click();
        driver.findElement(By.xpath("//input[@id='bankacno']")).sendKeys(string);
    }

    @When("User enter IFSC Code {string}")
    public void user_enter_ifsc_code(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='bankifsc']")).click();
        driver.findElement(By.xpath("//input[@id='bankifsc']")).sendKeys(string);
    }

    @When("User enter MICR {string}")
    public void user_enter_micr(String string) throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//input[@placeholder='Bank MICR']"));
        String attribute = element.getAttribute("value");
        if (attribute != null && !attribute.trim().isEmpty()) {
            System.out.println("Text box is filled with value:" + attribute);
        } else {
            driver.findElement(By.xpath("//input[@placeholder='Bank MICR']")).sendKeys(string);
        }
    }

    @When("User enter Bank Pincode {string}")
    public void user_enter_bank_pincode(String string) throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//input[@placeholder='Bank Pincode']"));
        String attribute = element.getAttribute("value");
        if (attribute != null && !attribute.trim().isEmpty()) {
            System.out.println("Text box is filled with value:" + attribute);
        } else {
            driver.findElement(By.xpath("//input[@placeholder='Bank Pincode']")).sendKeys(string);
        }
    }

    @When("User Click Verify & proceed")
    public void user_click_verify_proceed() throws InterruptedException {
        driver.findElement(By.xpath("//button[@class='b-btn bankverifysub']")).click();
        driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
        if (driver.findElement(By.xpath("//div[@class='verify-bank-sec']")).isDisplayed()) {
            driver.findElement(By.xpath("//a[text()='Proceed']")).click();
            WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));
            if (element2.isDisplayed()) {
                driver.findElement(By.xpath("//button[text()='OK']")).click();
                Set<String> windowHandles1 = driver.getWindowHandles();
                ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
                driver.switchTo().window(li1.get(1));
                driver.navigate().refresh();
                WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
                refresh.click();
                WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                driver.switchTo().frame(element4);
                driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();
                driver.switchTo().defaultContent();
                WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                driver.switchTo().frame(iframe);
                WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
                String text = element33.getText();
                System.out.println(text);
                if (text.contains("OTP to verify your Mobile Number")) {
                    WebElement element3 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element3.getText();
                    System.out.println("The OTP Message is " + text2);
                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);
                    if (matcher.find()) {
                        otp = matcher.group();
                    }
                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));
                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);
                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                } else {
                    driver.switchTo().defaultContent();
                    WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                    driver.switchTo().frame(element5);
                    driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();
                    driver.switchTo().defaultContent();
                    WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                    driver.switchTo().frame(iframe2);
                    WebElement element6 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element6.getText();
                    System.out.println("The OTP Message is " + text2);
                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);
                    if (matcher.find()) {
                        otp = matcher.group();
                    }
                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));
                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);
                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                }
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("window.scrollBy(0, 500);");
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                js.executeScript("document.body.style.zoom='0.5'");
                WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                driver.findElement(By.xpath("//button[text()='Accept']")).click();
            }
        }
        driver.findElement(By.xpath("//input[@id='email']")).click();
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ekycautomationtesting@gmail.com");
        driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        driver.navigate().to("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        WebElement otp1 = driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
        String text = otp1.getText();
        System.err.println(text);
        String otp = null;
        Pattern pattern = Pattern.compile("\\b\\d{4}\\b");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            otp = matcher.group();
        }
        System.out.println("OTP: " + otp);
        String[] otpDigits = otp.split("");
        String digit1 = otpDigits[0];
        String digit2 = otpDigits[1];
        String digit3 = otpDigits[2];
        String digit4 = otpDigits[3];
        System.out.println("Digit 1: " + digit1);
        System.out.println("Digit 2: " + digit2);
        System.out.println("Digit 3: " + digit3);
        System.out.println("Digit 4: " + digit4);
        driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]")).click();
        driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();
        driver.switchTo().defaultContent();
        driver.switchTo().window(li1.get(0));
        driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
        driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigits);
        driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
        WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));
        if (element2.isDisplayed()) {
            driver.findElement(By.xpath("//a[@class='ok_btn']")).click();
        } else {
            System.out.println("No Account Aggregator Pop up Showing");
        }
    }

    @Then("Verify the Statement not Fetch if should not enter Valid account number")
    public void verify_the_statement_not_fetch_if_should_not_enter_valid_account_number() throws InterruptedException {
        WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
        String text = element2.getText();
        System.out.println(text);
        if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
            System.out.println("6 months Statement Fetched automatically");
        } else {
            System.out.println("Statement not Fetch ");
        }
    }

    @Then("User Click Try Another Bank")
    public void user_click_try_another_bank() {
        driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_out']")).click();
    }

    @Then("User Click Enter Bank Details Manually Again")
    public void user_click_enter_bank_details_manually_again() {
        driver.findElement(By.xpath("//a[@class='bank_details_manually bank_details_in']")).click();
    }

    @Then("Verify the All the Text Field is Blank")
    public void verify_the_all_the_text_field_is_blank() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//input[@id='bankacno']"));
        String data = element.getAttribute("value");
        System.out.println("The entered Bank Account Number is " + data);
        if (data.isEmpty()) {
            System.out.println("Verified Bank Account Field is Blank");
        } else {
            System.out.println("Verified Bank Account Field is Not Blank");
        }
        WebElement element1 = driver.findElement(By.xpath("//input[@id='bankifsc']"));
        String domAttribute1 = element1.getAttribute("value");
        System.out.println("The entered IFSC Code is " + domAttribute1);
        if (domAttribute1.isEmpty()) {
            System.out.println("Verified IFSC Field is Blank");
        } else {
            System.out.println("Verified IFSC Field is Not Blank");
        }
        WebElement element2 = driver.findElement(By.xpath("//input[@id='bankmicr']"));
        String domAttribute2 = element2.getAttribute("value");
        System.out.println("The entered Bank MICR  is " + domAttribute2);
        if (domAttribute2.isEmpty()) {
            System.out.println("Verified Bank MICR Field is Blank");
        } else {
            System.out.println("Verified Bank MICR Field is Not Blank");
        }
        WebElement element3 = driver.findElement(By.xpath("//input[@id='bankname']"));
        String domAttribute3 = element3.getAttribute("value");
        System.out.println("The entered Bank Name  is " + domAttribute3);
        if (domAttribute2.isEmpty()) {
            System.out.println("Verified Bank Name Field is Blank");
        } else {
            System.out.println("Verified Bank Name Field is Not Blank");
        }
    }

    @When("User Check the FIP or Non FIP bank then proceed")
    public void user_check_the_fip_or_non_fip_bank_then_proceed() throws InterruptedException {
        driver.findElement(By.xpath("//button[@class='b-btn bankverifysub']")).click();
        driver.findElement(By.xpath("//a[text()='Proceed Anyway']")).click();
        String title = driver.getCurrentUrl();
        System.out.println(title);
        if (title.equalsIgnoreCase("https://open.navia.co.in/bank_details_aggree.php")) {
            driver.findElement(By.xpath("//a[text()='Proceed']")).click();
            WebElement element2 = driver.findElement(By.xpath("(//div[@role='alertdialog'])[1]"));
            if (element2.isDisplayed()) {
                driver.findElement(By.xpath("//button[text()='OK']")).click();
                Set<String> windowHandles1 = driver.getWindowHandles();
                ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
                driver.switchTo().window(li1.get(1));
                driver.navigate().refresh();
                WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
                refresh.click();
                WebElement element4 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                driver.switchTo().frame(element4);
                driver.findElement(By.xpath("(//div[@class='m'])[1]")).click();
                driver.switchTo().defaultContent();
                WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                driver.switchTo().frame(iframe);
                WebElement element33 = driver.findElement(By.xpath("//div[@id='mail']"));
                String text = element33.getText();
                System.out.println(text);
                if (text.contains("OTP to verify your Mobile Number")) {
                    WebElement element3 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element3.getText();
                    System.out.println("The OTP Message is " + text2);
                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);
                    if (matcher.find()) {
                        otp = matcher.group();
                    }
                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));
                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);
                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                } else {
                    driver.switchTo().defaultContent();
                    WebElement element5 = driver.findElement(By.xpath("//iframe[@name='ifinbox']"));
                    driver.switchTo().frame(element5);
                    driver.findElement(By.xpath("(//div[@class='m'])[2]")).click();
                    driver.switchTo().defaultContent();
                    WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                    driver.switchTo().frame(iframe2);
                    WebElement element6 = driver.findElement(By.xpath("//pre[contains(text(),'OTP to verify your Mobile Number')]"));
                    String text2 = element6.getText();
                    System.out.println("The OTP Message is " + text2);
                    String otp = "";
                    Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher = pattern.matcher(text2);
                    if (matcher.find()) {
                        otp = matcher.group();
                    }
                    System.out.println("Extracted OTP: " + otp);
                    String digit1 = String.valueOf(otp.charAt(0));
                    String digit2 = String.valueOf(otp.charAt(1));
                    String digit3 = String.valueOf(otp.charAt(2));
                    String digit4 = String.valueOf(otp.charAt(3));
                    String digit5 = String.valueOf(otp.charAt(4));
                    String digit6 = String.valueOf(otp.charAt(5));
                    System.out.println("Individual digits of OTP:");
                    System.out.println("Digit 1: " + digit1);
                    System.out.println("Digit 2: " + digit2);
                    System.out.println("Digit 3: " + digit3);
                    System.out.println("Digit 4: " + digit4);
                    System.out.println("Digit 5: " + digit5);
                    System.out.println("Digit 6: " + digit6);
                    driver.switchTo().defaultContent();
                    driver.switchTo().window(li1.get(0));
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[1]")).sendKeys(digit1);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[2]")).sendKeys(digit2);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[3]")).sendKeys(digit3);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[4]")).sendKeys(digit4);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[5]")).sendKeys(digit5);
                    driver.findElement(By.xpath("(//input[@autocomplete='one-time-code'])[6]")).sendKeys(digit6);
                }
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("window.scrollBy(0, 500);");
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                js.executeScript("document.body.style.zoom='0.5'");
                WebElement iciciBank = driver.findElement(By.xpath("(//button[@type='button'])[2]"));
                driver.findElement(By.xpath("//button[text()='Continue']")).click();
                driver.findElement(By.xpath("//button[text()='Accept']")).click();
            }
        }
        driver.findElement(By.xpath("//input[@id='email']")).click();
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("ekycautomationtesting@gmail.com");
        driver.findElement(By.xpath("//button[text()='Send OTP']")).click();
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        driver.navigate().to("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AeZLP98Nx4kb7r-4RZxGrVQtj5QaSyju8lo1mLNGcva6iZgbCc3ChrzQFN4cYcp73fpv9QjLsVGZ9w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S118533030%3A1734410613493850&ddm=1");
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ekycautomationtesting@gmail.com");
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("NaviaAutomationTesting@24");
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        WebElement otp1t = driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td//following-sibling::span[contains(text(),'Dear')])[1]"));
        String textt = otp1t.getText();
        System.err.println(textt);
        String otpt = null;
        Pattern patternt = Pattern.compile("\\b\\d{4}\\b");
        Matcher matchert = patternt.matcher(textt);
        if (matchert.find()) {
            otpt = matchert.group();
        }
        System.out.println("OTP: " + otpt);
        String[] otpDigitst = otpt.split("");
        String digit1t = otpDigitst[0];
        String digit2t = otpDigitst[1];
        String digit3t = otpDigitst[2];
        String digit4t = otpDigitst[3];
        System.out.println("Digit 1: " + digit1t);
        System.out.println("Digit 2: " + digit2t);
        System.out.println("Digit 3: " + digit3t);
        System.out.println("Digit 4: " + digit4t);
        driver.findElement(By.xpath("(//span[text()='OTP Verification']//ancestor::td[1]//ancestor::tr[1]/td[2])[1]")).click();
        driver.findElement(By.xpath("//div[@aria-label='Delete']")).click();
        driver.switchTo().defaultContent();
        driver.switchTo().window(li1.get(0));
        driver.findElement(By.xpath("(//a[text()='Okay'])[1]")).click();
        driver.findElement(By.xpath("//input[@name='emailotp']")).sendKeys(otpDigitst);
        driver.findElement(By.xpath("(//button[text()='Verify'])[3]")).click();
        WebElement element2 = driver.findElement(By.xpath("//div[@id='account-aggregator']"));
        if (element2.isDisplayed()) {
            driver.findElement(By.xpath("//a[@class='ok_btn']")).click();
        }
    }

    @Then("Check without fill any details click the next button showing error popup")
    public void check_without_fill_any_details_click_the_next_button_showing_error_popup() {
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement maritalStatus = driver.findElement(By.xpath("//span[contains(text(),'marital')]"));
        boolean displayed = maritalStatus.isDisplayed();
        System.out.println("Please Select Marital Status Error Message Showing: " + displayed);
        if (displayed) {
            js.executeScript("arguments[0].style.border='3px solid red'", maritalStatus);
        }
        WebElement mothersName = driver.findElement(By.xpath("(//span[contains(text(),'mother')])[1]"));
        boolean displayed1 = mothersName.isDisplayed();
        System.out.println("Enter Mother's name Error Message Showing: " + displayed1);
        if (displayed1) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName);
        }
        WebElement fathersName = driver.findElement(By.xpath("(//span[contains(text(),'father')])[1]"));
        boolean displayed2 = fathersName.isDisplayed();
        System.out.println("Enter Father's name Error Message Showing: " + displayed2);
        if (displayed2) {
            js.executeScript("arguments[0].style.border='3px solid red'", fathersName);
        }
        WebElement educationalQualification = driver.findElement(By.xpath("//span[contains(text(),'Please educational qualification')]"));
        boolean displayed3 = educationalQualification.isDisplayed();
        System.out.println("Please educational qualification Error Message Showing: " + displayed3);
        if (displayed3) {
            js.executeScript("arguments[0].style.border='3px solid red'", educationalQualification);
        }
        WebElement occupation = driver.findElement(By.xpath("//span[contains(text(),'Please select occupation')]"));
        boolean displayed4 = occupation.isDisplayed();
        System.out.println("Please select occupation Error Message Showing: " + displayed4);
        if (displayed4) {
            js.executeScript("arguments[0].style.border='3px solid red'", occupation);
        }
        WebElement stockMarketExperience = driver.findElement(By.xpath("//span[contains(text(),'Please select experienced in stock market')]"));
        boolean displayed5 = stockMarketExperience.isDisplayed();
        System.out.println("Please select experienced in stock market Error Message Showing: " + displayed5);
        if (displayed5) {
            js.executeScript("arguments[0].style.border='3px solid red'", stockMarketExperience);
        }
        WebElement sourceOfIncome = driver.findElement(By.xpath("//span[contains(text(),'Please select source of income')]"));
        boolean displayed6 = sourceOfIncome.isDisplayed();
        System.out.println("Please select source of income Error Message Showing: " + displayed6);
        if (displayed6) {
            js.executeScript("arguments[0].style.border='3px solid red'", sourceOfIncome);
        }
    }

    @Then("User Occupation for others field")
    public void user_occupation_for_others_field() {
        driver.findElement(By.xpath("//label[text()='Others (please specify)']//parent::div")).click();
    }

    @Then("User enter Source of Income for Others Select")
    public void user_enter_source_of_income_for_others_select() {
        driver.findElement(By.xpath("//label[text()='Others']//parent::div")).click();
    }

    @Then("User Verify the Source of Income and Occupation Text popup")
    public void user_verify_the_source_of_income_and_occupation_text_popup() throws InterruptedException {
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement maritalStatus = driver.findElement(By.xpath("//span[contains(text(),'Please Enter Your Occupation')]"));
        boolean displayed = maritalStatus.isDisplayed();
        System.out.println("Please Enter Your Occupation Error Message Showing: " + displayed);
        if (displayed) {
            js.executeScript("arguments[0].style.border='3px solid red'", maritalStatus);
        }
        WebElement mothersName = driver.findElement(By.xpath("//span[contains(text(),'Source')]"));
        boolean displayed1 = mothersName.isDisplayed();
        System.out.println("Please enter your source income " + displayed1);
        if (displayed1) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName);
        }
        WebElement mothersName2 = driver.findElement(By.xpath("//span[contains(text(),'Nationality')]"));
        boolean displayed12 = mothersName2.isDisplayed();
        System.out.println("Please enter Nationality Others " + displayed12);
        if (displayed12) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName2);
        }
        WebElement mothersName21 = driver.findElement(By.xpath("//span[contains(text(),'Select country of birth')]"));
        boolean displayed121 = mothersName21.isDisplayed();
        System.out.println("Please Select country of birth " + displayed121);
        if (displayed121) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName21);
        }
        WebElement mothersName212 = driver.findElement(By.xpath("(//span[contains(text(),'Identification Number')])[1]"));
        boolean displayed1212 = mothersName212.isDisplayed();
        System.out.println("Enter Your Identification Number" + displayed1212);
        if (displayed1212) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName212);
        }
    }

    @Then("User enter Spouse Name {string}")
    public void user_enter_spouse_name(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='Spouse Name']")).sendKeys(string);
    }

    @Then("User enter Other Specify Occupation {string}")
    public void user_enter_other_specify_occupation(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='Occupation *']")).sendKeys(string);
    }

    @Then("User enter Source of Income Others {string}")
    public void user_enter_source_of_income_others(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='Source of Income *']")).sendKeys(string);
    }

    @Then("User enter Nationality Other\\(please Specify) {string}")
    public void user_enter_nationality_other_please_specify(String string) throws InterruptedException {
        driver.findElement(By.xpath("//input[@placeholder='Nationality Others']")).sendKeys(string);
    }

    @Then("User Verify Valid Identification Number Popup")
    public void user_verify_valid_identification_number_popup() {
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement mothersName212 = driver.findElement(By.xpath("//span[contains(text(),'valid')]"));
        boolean displayed1212 = mothersName212.isDisplayed();
        System.out.println("Enter Your valid Identification Number" + displayed1212);
        if (displayed1212) {
            js.executeScript("arguments[0].style.border='3px solid red'", mothersName212);
        }
    }

    @Then("User Select Nationality Other\\(please Specify) {string} and Select Country of Birth {string}")
    public void user_select_nationality_other_please_specify_and_select_country_of_birth(String string, String string2)
            throws InterruptedException {
        driver.findElement(By.xpath("//span[@class='select2-selection__arrow']")).click();
        WebElement element = driver.findElement(By.xpath("//select[@id='cob']"));
        Select s = new Select(element);
        s.selectByVisibleText(" BRITISH INDIAN OCEAN TERRITORY");
        driver.findElement(By.xpath("//input[@placeholder='Nationality Others']")).sendKeys(string);
    }

    @Then("User Check Declaration Link")
    public void user_check_declaration_link() throws InterruptedException {
        driver.findElement(By.xpath("//a[text()=' Declaration']")).click();
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        int size = li1.size();
        System.out.println(size);
        driver.switchTo().window(li1.get(2));
        driver.close();
        driver.switchTo().window(li1.get(0));
    }

    @Then("User Click Next for Personal Details")
    public void user_click_next_for_personal_details() throws InterruptedException {
        driver.findElement(By.xpath("//button[@id='submitform']")).click();
    }

    @When("User does not upload documents and clicks the {string} button")
    public void user_does_not_upload_documents_and_clicks_the_button(String string) throws InterruptedException {
        driver.findElement(By.xpath("//button[@id='" + string + "']")).click();
    }

    @Then("Verify popups for:")
    public void verify_popups_for(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<String> expectedMessages = dataTable.asList();
        System.out.println(expectedMessages);
        WebElement element = driver.findElement(By.xpath("//span[contains(text(),'upload pan')]"));
        String actualMessage = element.getText();
        System.out.println(actualMessage);
        for (String expected : expectedMessages) {
            if (actualMessage.contains(expected)) {
                System.out.println("Verified the Please Upload Bank Proof Popup Shown" + actualMessage);
            } else {
                System.out.println("Verified the Please Upload Bank Proof Popup Not Shown" + actualMessage);
            }
        }
        System.out.println("All expected messages are verified successfully.");
    }

    @When("Last three months' statement is fetched")
    public void last_three_months_statement_is_fetched() throws InterruptedException {
        WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-bankproof-container']"));
        String text = element2.getText();
        System.out.println("Fetched text: " + text);
        if (text.contains("Latest 3 Month Bank Statement (With IFSC Code)")) {
            System.out.println("6 months Statement Fetched automatically");
            driver.findElement(By.xpath("(//button[text()='View'])[1]")).click();
            driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
            proceedWithUpload = false;
        } else {
            WebElement element = driver.findElement(By.xpath("(//span[@class='form-error'])[1]"));
            String text2 = element.getText();
            System.out.println("6 months Statement Not Fetched: " + text2);
            proceedWithUpload = true;
        }
    }

    @When("User Click Bank Proof, Select {string} and Click upload")
    public void user_click_bank_proof_select_and_click_upload(String string) throws InterruptedException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[@class='select2-selection__arrow']")).click();
            driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
        }
    }

    @When("User uploads a Bank proof more than 3MB in PDF format")
    public void user_uploads_a_bank_proof_more_than_3mb_in_pdf_format() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3PDF");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Negative.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a Bank proof more than 3MB in image format")
    public void user_uploads_a_bank_proof_more_than_3mb_in_image_format() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3Image");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
            driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::input[@value='x']")).click();
        }
    }

    @When("User uploads a protected PDF Bank proof more than 3MB")
    public void user_uploads_a_protected_pdf_bank_proof_more_than_3mb() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Protected");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Proof_protected_5MB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a protected PDF Bank proof less than 3MB")
    public void user_uploads_a_protected_pdf_bank_proof_less_than_3mb() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a corrupted PDF Bank proof more than 3MB")
    public void user_uploads_a_corrupted_pdf_bank_proof_more_than_3mb() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Corrupted");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a corrupted PDF Bank proof less than 3MB")
    public void user_uploads_a_corrupted_pdf_bank_proof_less_than_3mb() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Corrupted");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Crypted_File_2KB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a Bank proof less than 3MB in PDF format")
    public void user_uploads_a_bank_proof_less_than_3mb_in_pdf_format() throws InterruptedException, AWTException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[1]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_PDF");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @Then("Verify popup for size limit Bank Proof")
    public void verify_popup_for_size_limit_bank_proof() throws InterruptedException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            WebElement element = driver.findElement(By.xpath("//p[text()='your file is over 3 MB']"));
            String text = element.getText();
            System.out.println(text);
            if (text.contains("3")) {
                System.out.println(text + "Popup Shown");
                driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
            } else {
                System.out.println("Popup Not Shown");
            }
        }
    }

    @Then("Accept the file Bank Proof")
    public void accept_the_file_bank_proof() throws InterruptedException {
        if (!proceedWithUpload) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");
            driver.findElement(By.xpath("//button[text()='PROCEED']")).click();
            driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::input[@value='x']")).click();
        }
    }

    @Then("User clicks {string} and verifies the content")
    public void user_clicks_and_verifies_the_content(String string) throws InterruptedException {
        System.out.println("syso");
    }

    @When("User uploads a PAN card more than 3MB in PDF format")
    public void user_uploads_a_pan_card_more_than_3mb_in_pdf_format() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_Proof_M3MPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Pan_Negative.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @Then("Verify popup for size limit")
    public void verify_popup_for_size_limit() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//p[text()='your file is over 3 MB']"));
        String text = element.getText();
        System.out.println(text);
        if (text.contains("3")) {
            System.out.println(text + "Popup Shown");
            driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
        } else {
            System.out.println("Popup Not Shown");
        }
    }

    @When("User uploads a PAN card more than 3MB in image format")
    public void user_uploads_a_pan_card_more_than_3mb_in_image_format() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_Proof_M3MImage");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Pan_Image_Negative.jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
        driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[text()='x']")).click();
    }

    @When("User uploads a protected PDF PAN card more than 3MB")
    public void user_uploads_a_protected_pdf_pan_card_more_than_3mb() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_M3M_ProtectedPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Pan_Positive_protected_5MB.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @When("User uploads a protected PDF PAN card less than 3MB")
    public void user_uploads_a_protected_pdf_pan_card_less_than_3mb() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3M_ProtectedPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Pan_Positive_protected_2kb.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @Then("Accept the file")
    public void accept_the_file() throws InterruptedException {
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");
        driver.findElement(By.xpath("//button[text()='PROCEED']")).click();
    }

    @When("User uploads a corrupted PDF PAN card more than 3MB")
    public void user_uploads_a_corrupted_pdf_pan_card_more_than_3mb() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//div[@class='document_upload']//descendant::span[text()='x']")).click();
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_M3M_CorruptedPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @Then("Verify popup for corruption")
    public void verify_popup_for_corruption() {
    }

    @When("User uploads a corrupted PDF PAN card less than 3MB")
    public void user_uploads_a_corrupted_pdf_pan_card_less_than_3mb() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3M_CorruptedPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Corrupted_File_2KB.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @Then("Verify message {string}")
    public void verify_message(String string) throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//div[text()='Your Proof was corrupted']"));
        String text = element.getText();
        System.out.println(text);
        if (string.contains(text)) {
            System.out.println("Verified File is Corrupted");
            driver.findElement(By.xpath("//button[text()='OK']")).click();
        } else {
            System.out.println("Verified File is Not Corrupted");
        }
    }

    @When("User uploads a PAN card less than 3MB in PDF format")
    public void user_uploads_a_pan_card_less_than_3mb_in_pdf_format() throws AWTException, InterruptedException {
        driver.findElement(By.xpath("//label[contains(@class,'btn_upload secongbtn_upload')]")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Pan_proof\\Pan_proof_L3MPDF");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Pan_Positive.pdf");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    @When("User uploads a signature image more than 3MB")
    public void user_uploads_a_signature_image_more_than_3mb() throws InterruptedException, AWTException {
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
        driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
        driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Signature_Proof\\ImageM3M");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
        driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();
    }

    @When("User uploads a signature image less than 3MB")
    public void user_uploads_a_signature_image_less_than_3mb() throws InterruptedException, AWTException {
        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        robot.keyPress(KeyEvent.VK_DOWN);
        robot.keyRelease(KeyEvent.VK_DOWN);
        driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
        driver.findElement(By.xpath("//button[@id='upload_sign']")).click();
        driver.findElement(By.xpath("//label[@id='drawimagerestcl']")).click();
        StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Signature_Proof\\ImageL3M");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        StringSelection s2 = new StringSelection("Signature_Positive_Image.jpg");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
        driver.findElement(By.xpath("(//span[@id='removeImage2'])[1]")).click();
    }

    @When("User draws a signature and submits it")
    public void user_draws_a_signature_and_submits_it() throws InterruptedException, AWTException {
        driver.findElement(By.xpath("//input[@id='sig-dataUrl']//parent::div")).click();
        WebElement canvas = driver.findElement(By.xpath("//canvas[@id='sigCanvas']"));
        int canvasX = canvas.getLocation().getX();
        int canvasY = canvas.getLocation().getY();
        int canvasWidth = canvas.getSize().getWidth();
        int canvasHeight = canvas.getSize().getHeight();
        int browserOffsetX = 10;
        int browserOffsetY = 100;
        int startX = canvasX + browserOffsetX + canvasWidth / 4;
        int startY = canvasY + browserOffsetY + canvasHeight / 4;
        Robot robot = new Robot();
        for (int i = 0; i < 500; i++) {
            int dotX1 = startX + 2;
            int dotY1 = startY + 20;
            robot.mouseMove(dotX1, dotY1);
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            Thread.sleep(50);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
            int dotX2 = dotX1 + 30;
            int dotY2 = dotY1;
            robot.mouseMove(dotX2, dotY2);
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        }
        driver.findElement(By.xpath("//button[text()='Submit Signature']")).click();
    }

    @Then("Verify successful submission")
    public void verify_successful_submission() throws InterruptedException {
    }

    @Then("User clicks {string} and verifies the bank statement from the Account Aggregator")
    public void user_clicks_and_verifies_the_bank_statement_from_the_account_aggregator(String string) {
    }

    @When("Last three months' statement is fetched for Financial Statements")
    public void last_three_months_statement_is_fetched_for_financial_statements()
            throws InterruptedException, AWTException {
        Robot robot = new Robot();
        for (int i = 0; i < 100; i++) {
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyPress(KeyEvent.VK_DOWN);
        }
        WebElement element2 = driver.findElement(By.xpath("//span[@id='select2-finproof-container']"));
        String text = element2.getText();
        System.out.println("Fetched text: " + text);
        if (text.contains("6 Month Bank Statement ( Jul2024 - Jan2025 )")) {
            System.out.println("6 months Statement Not Fetched: " + text);
            driver.findElement(By.xpath("(//button[text()='View'])[2]")).click();
            driver.findElement(By.xpath("(//button[@class='close-button'])[1]")).click();
            proceedWithUploadFS = false;
        } else {
            WebElement element = driver.findElement(By.xpath("(//span[@class='form-error'])[1]"));
            String text2 = element.getText();
            System.out.println("6 months Statement Not Fetched: " + text2);
            proceedWithUploadFS = true;
        }
    }

    @Then("User clicks {string} and verifies the Financial Statements from the Account Aggregator")
    public void user_clicks_and_verifies_the_financial_statements_from_the_account_aggregator(String string)
            throws InterruptedException {
    }

    @Then("User Click Financial Statements, Select {string} and Click upload")
    public void user_click_financial_statements_select_and_click_upload(String string)
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("//div[@class='select_field  ']//descendant::span[@class='select2-selection__arrow']")).click();
            driver.findElement(By.xpath("//li[text()='" + string + "']")).click();
        }
    }

    @When("User uploads a Financial Statements more than 3MB in PDF format")
    public void user_uploads_a_financial_statements_more_than_3mb_in_pdf_format()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3PDF");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Negative.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a Financial Statements more than 3MB in image format")
    public void user_uploads_a_financial_statements_more_than_3mb_in_image_format()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3Image");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Signature_Negative_Image.jpg");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            driver.findElement(By.xpath("//button[text()='Use Orginal']")).click();
            driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::span[@id='removeImage5']")).click();
        }
    }

    @When("User uploads a protected PDF Financial Statements more than 3MB")
    public void user_uploads_a_protected_pdf_financial_statements_more_than_3mb()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Protected");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Proof_protected_5MB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @Then("Verify popup for size limit Financial Statements")
    public void verify_popup_for_size_limit_financial_statements() throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a protected PDF Financial Statements less than 3MB")
    public void user_uploads_a_protected_pdf_financial_statements_less_than_3mb()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Protected");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_proof_protected_2kb.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a corrupted PDF Financial Statements more than 3MB")
    public void user_uploads_a_corrupted_pdf_financial_statements_more_than_3mb()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_MT3_Corrupted");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Corrupted_5MB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @When("User uploads a corrupted PDF Financial Statements less than 3MB")
    public void user_uploads_a_corrupted_pdf_financial_statements_less_than_3mb()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_Corrupted");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Crypted_File_2KB.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @Then("Verify message {string} for Financial Statements")
    public void verify_message_for_financial_statements(String string) throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//div[text()='Your Proof was corrupted']"));
        String text = element.getText();
        System.out.println(text);
        if (string.contains(text)) {
            System.out.println("Verified File is Corrupted");
            driver.findElement(By.xpath("//button[text()='OK']")).click();
        } else {
            System.out.println("Verified File is Not Corrupted");
        }
    }

    @When("User uploads a Financial Statements less than 3MB in PDF format")
    public void user_uploads_a_financial_statements_less_than_3mb_in_pdf_format()
            throws InterruptedException, AWTException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("(//label[contains(@class,'btn_upload')])[3]")).click();
            StringSelection s1 = new StringSelection("C:\\Users\\Venkateshwaran\\Desktop\\Ekyc\\Bank_Proof\\Bank_Proof_LT3_PDF");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s1, null);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            StringSelection s2 = new StringSelection("Bank_Pass_Book_Entries_Positive.pdf");
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s2, null);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        }
    }

    @Then("Verify popup for size limit Financial Proof")
    public void verify_popup_for_size_limit_financial_proof() throws InterruptedException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            WebElement element = driver.findElement(By.xpath("//div[@id='popmodel']//descendant::p"));
            String text = element.getText();
            System.out.println(text);
            if (text.contains("3")) {
                System.out.println(text + "Popup Shown");
                driver.findElement(By.xpath("//ancestor::div[@id='popmodel']//descendant::a[text()='Okay']")).click();
            } else {
                System.out.println("Popup Not Shown");
            }
        }
    }

    @Then("Accept the file Financial Proof")
    public void accept_the_file_financial_proof() throws InterruptedException {
        if (!proceedWithUploadFS) {
            System.out.println("Skipping upload step because the statement was fetched automatically.");
            return;
        } else {
            driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("Testing");
            driver.findElement(By.xpath("//button[text()='PROCEED']")).click();
            driver.findElement(By.xpath("//div[@class='rmvebtn']//descendant::span[@id='removeImage5']")).click();
        }
    }

    @When("User enables {string}")
    public void user_enables(String string) {
        driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();
    }

    @Then("Verify the segment is always ticked")
    public void verify_the_segment_is_always_ticked() {
        List<WebElement> elements = driver.findElements(By.xpath("//div[@id='segments']//descendant::input"));
        int size2 = elements.size();
        System.out.println(size2);
        if (size2 == 3) {
            System.out.println("Verifed all segments is already ticked");
        } else {
            System.out.println("Verifed all segments is not ticked");
        }
        for (WebElement webElement : elements) {
            String text = webElement.getText();
            Dimension size = webElement.getSize();
            System.out.println(text);
            System.out.println(size);
        }
    }

    @When("User disables {string}")
    public void user_disables(String string) {
        driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();
    }

    @Then("Verify financial statement is disabled")
    public void verify_financial_statement_is_disabled() {
        driver.findElement(By.xpath("(//label[@class='switch-paddle'])[1]")).click();
    }

    @When("User selects {string}")
    public void user_selects(String string) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        for (int i = 0; i < 100; i++) {
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyPress(KeyEvent.VK_DOWN);
        }
        driver.findElement(By.xpath("//label[text()='" + string + "']//preceding-sibling::input")).click();
    }

    @When("User deselects {string}")
    public void user_deselects(String string) throws InterruptedException {
        driver.findElement(By.xpath("//label[text()='" + string + "']//preceding-sibling::input")).click();
    }

    @When("User deselects all three options and clicks {string}")
    public void user_deselects_all_three_options_and_clicks(String string) throws InterruptedException {
        driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
    }

    @When("User clicks Add Nominee Button")
    public void user_clicks_add_nominee_button() {
        driver.findElement(By.xpath("//button[text()='Add Nominee']")).click();
    }

    @Then("Verify functionality")
    public void verify_functionality() {
    }

    @When("User does not enter nominee details")
    public void user_does_not_enter_nominee_details() throws AWTException {
        Robot robot = new Robot();
        for (int i = 0; i < 100; i++) {
            robot.keyPress(KeyEvent.VK_DOWN);
            robot.keyPress(KeyEvent.VK_DOWN);
        }
        driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
    }

    @Then("Verify all error popups")
    public void verify_all_error_popups() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath("//input[@name='nominee_name1']//following-sibling::span"));
        String text = element.getText();
        js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element);
        System.err.println(text);
        WebElement element1 = driver.findElement(By.xpath("//input[@name='nominee_mobile1']//following-sibling::span"));
        String text1 = element1.getText();
        System.err.println(text1);
        js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element1);
        WebElement element2 = driver.findElement(By.xpath("(//span[text()='Please enter Relation with Account holder'])[1]"));
        String text2 = element2.getText();
        System.out.println(text2);
        js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element2);
        WebElement element3 = driver.findElement(By.xpath("(//input[@name='nominee_dob1']//following-sibling::span)[1]"));
        String text3 = element3.getText();
        System.out.println(text3);
        js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element3);
        WebElement element4 = driver.findElement(By.xpath("(//input[@name='nominee_email1']//following-sibling::span)[1]"));
        String text4 = element4.getText();
        System.out.println(text4);
        js.executeScript("arguments[0].style.backgroundColor = 'yellow'", element4);
    }

    @Then("Verify popup message for {string} icon")
    public void verify_popup_message_for_icon(String string) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        for (int i = 0; i < 100; i++) {
            robot.keyPress(KeyEvent.VK_UP);
            robot.keyPress(KeyEvent.VK_UP);
        }
        WebElement element = driver.findElement(By.xpath("(//i[@data-events='resize'])[1]"));
        Actions ac = new Actions(driver);
        ac.moveToElement(element).perform();
        WebElement element2 = driver.findElement(By.xpath("//div[@id='oggggi-tooltip']"));
        String text = element2.getText();
        System.out.println(text);
        js.executeScript("arguments[0].style.backgroundColor = 'red'", element2);
    }

    @When("User enters details for Nominee {int}:")
    public void user_enters_details_for_nominee(Integer int1, io.cucumber.datatable.DataTable dataTable)
            throws InterruptedException {
        Map<String, String> nomineeDetails = dataTable.asMap(String.class, String.class);
        if (nomineeDetails.containsKey("PAN/Aadhaar Number")) {
            WebElement panField = driver.findElement(By.name("nominee_pan1"));
            panField.sendKeys(nomineeDetails.get("PAN/Aadhaar Number"));
        }
        if (nomineeDetails.containsKey("Name")) {
            WebElement nameField = driver.findElement(By.name("nominee_name1"));
            nameField.sendKeys(nomineeDetails.get("Name"));
        }
        if (nomineeDetails.containsKey("Mobile")) {
            WebElement mobileField = driver.findElement(By.name("nominee_mobile1"));
            mobileField.sendKeys(nomineeDetails.get("Mobile"));
        }
        if (nomineeDetails.containsKey("Address")) {
            WebElement element = driver.findElement(By.xpath("//input[@id='clientadrs']"));
            element.click();
            WebElement addressField = driver.findElement(By.name("nominee_address1"));
            addressField.sendKeys(nomineeDetails.get("Address"));
        }
        if (nomineeDetails.containsKey("Pin Code")) {
            WebElement pinCodeField = driver.findElement(By.name("nominee_pincode1"));
            pinCodeField.sendKeys(nomineeDetails.get("Pin Code"));
        }
        if (nomineeDetails.containsKey("Relation")) {
            WebElement relationField = driver.findElement(By.xpath("(//span[@class='select2-selection__arrow'])[3]"));
            relationField.click();
            WebElement element = driver.findElement(By.xpath("//span[@class='select2-results']"));
            Select s = new Select(element);
            s.selectByVisibleText(nomineeDetails.get("Relation"));
        }
        if (nomineeDetails.containsKey("Date of Birth")) {
            WebElement dobField = driver.findElement(By.name("nominee_dob1"));
            dobField.sendKeys(nomineeDetails.get("Date of Birth"));
        }
        if (nomineeDetails.containsKey("Email ID")) {
            WebElement emailField = driver.findElement(By.name("nominee_email1"));
            emailField.sendKeys(nomineeDetails.get("Email ID"));
        }
    }

    @When("User does not enter nominee {int} details")
    public void user_does_not_enter_nominee_details(Integer int1) {
    }

    @When("User verifies that share percentage is equally distributed")
    public void user_verifies_that_share_percentage_is_equally_distributed() {
    }

    @When("User removes a nominee and clicks {string} on the document upload page")
    public void user_removes_a_nominee_and_clicks_on_the_document_upload_page(String string) {
    }

    @Then("Verify functionality and spelling")
    public void verify_functionality_and_spelling() {
    }

    @Given("User Launch The {string} Url")
    public void user_launch_the_url(String string) throws InterruptedException {
        switch (string) {
        case "Sign up (Phone No)":
            driver.navigate().to("https://open.navia.co.in/");
            break;
        case "OTP page":
            driver.navigate().to("https://open.navia.co.in/verify_otp.php");
            break;
        case "Digi Locker(Mobile)":
            driver.navigate().to("https://accounts.digitallocker.gov.in/signin/smart_v2/482aa6b65602478b22606ccfc49d4e36--en");
            break;
        case "Digi Locker(User Name)":
            driver.navigate().to("https://accounts.digitallocker.gov.in/signin/username_login/482aa6b65602478b22606ccfc49d4e36--en");
            break;
        case "Digi Locker(Aadhar)":
            driver.navigate().to("https://accounts.digitallocker.gov.in/signin/uid_login/482aa6b65602478b22606ccfc49d4e36--en");
            break;
        case "Digi Locker(Aadhar) Otp":
            driver.navigate().to("https://accounts.digitallocker.gov.in/signin/auth/signin_request_uid");
            break;
        case "Digi Locker (Security Pin)":
            driver.navigate().to("https://accounts.digitallocker.gov.in/signin/auth/verify_uid_otp");
            break;
        case "Digi Locker&Pan( Allow& deny)":
            driver.navigate().to("https://consent.digilocker.gov.in/consent-form?app_id=YL5E2CCA4E&jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiIsImtpZCI6IjFhYWY2MGMyMTk5ZjkxMTI2ZjcxMzFiMGJjNDk3OGI5In0.eyJhcHBfaWQiOiJZTDVFMkNDQTRFIiwiYWNrX2lkIjoiMDRjMmU5MmYtMjkwYS00ZjdkLTg5MzMtYmMwMmY1M2IyM2FhIiwiY2FsbGJhY2tfdXJsIjoiaHR0cHM6XC9cL2FwaS5kaWdpdGFsbG9ja2VyLmdvdi5pblwvcHVibGljXC9vYXV0aDJcL2NvbnNlbnRfY2FsbGJhY2siLCJpYXQiOjE3MTY4NzU0NzAsIm5iZiI6MTcxNjg3NTQ3MCwiZXhwIjoxNzE2ODc2OTcwfQ.msOYonrhbTx5t5nRjuJmaWwQhct8ca7SjWMn_tVD6DgeGVtsIvh_e0qTOARGah3RHfGfX5PxwCfQfR1ZVzqmXWBQezdCqH025ICHt7oy9JLzq6AxbJaaMOJa-0_RDfPVapF9y_vmvk0RSBjRmOXDRDCwv9FNawTan05XrGih9pFw9HTqOiPjagZz_wm5K7QxKon6Mvag8zJpMzkJI5yD5DFyYg4ua9EZGEOk6KGgbckVDeWTjX0OMR6wRi-Px_eiQrnB5F_13OfduztfU775pfuTr4uOIIk79G_b-oFwcg7z1itu5jzfkaCfD2S3hw1iw6ezsp_zoE2XFI3OydXMVg");
            break;
        case "Aadhar Verification (Click her for Aadhar Verification":
            driver.navigate().to("https://open.navia.co.in/aadhar_upload.php");
            break;
        case "Pan Verification":
            driver.navigate().to("https://open.navia.co.in/pan_card.php");
            break;
        case "Bank Verification ":
            driver.navigate().to("https://open.navia.co.in/bank_details.php");
            break;
        case "Contact detail Verification":
            driver.navigate().to("https://open.navia.co.in/dateofbirth.php");
            break;
        case "Personal & FATCA Details (Fetched from AADHAAR)":
            driver.navigate().to("https://open.navia.co.in/personal_data.php");
            break;
        case "Document Upload page":
            driver.navigate().to("https://open.navia.co.in/proof_upload.php");
            break;
        case "Photo Capturing":
            driver.navigate().to("https://open.navia.co.in/photo_capturing.php");
            break;
        case "Continue To Esign Pdf":
            driver.navigate().to("https://open.navia.co.in/uuid.php");
            break;
        case "Protean Aadhar number page":
            driver.navigate().to("https://esign.egov-nsdl.com/nsdl-esp/authenticate/auth-ra;jsessionid=654981055B4E680E2E8249E902623677.tomcat128?authMod=1#no-back-button");
            break;
        case "Otp page":
            driver.navigate().to("https://esign.egov-nsdl.com/nsdl-esp/authenticate/auth-ra;jsessionid=654981055B4E680E2E8249E902623677.tomcat128?authMod=1#no-back-button");
            break;
        case "Congrats page":
            driver.navigate().to("https://open.navia.co.in/congrats.php");
            break;
        case "Final Esigned Pdf":
            driver.navigate().to("https://open.navia.co.in/unsignedforms/rocket/NESIGN0000039442BQOPV3374B_signedFinal.pdf");
            break;
        default:
            System.out.println("Invalid Your URL Name");
            break;
        }
    }
    
    @When("User Select The One Money OTP")
    public void user_select_the_one_money_otp() throws InterruptedException {
    	
    	 Thread.sleep(1000);
    	
    	try {
    		
    		
    		WebElement element = driver.findElement(By.xpath("//button[text()=' Send OTP ']"));
    		element.click();
			
		} catch (Exception e) {
			
			WebDriverWait wai = new WebDriverWait(driver, java.time.Duration.ofMinutes(2));
	    	WebElement eleme = wai.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),' Send OTP')])[1]")));
	    	 JavascriptExecutor js = (JavascriptExecutor) driver;
	         js.executeScript("arguments[0].click();", eleme); 
		}
    	
    	
    	
        try {
           
            
            Set<String> windowHandles1 = driver.getWindowHandles();
            ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
            driver.switchTo().window(li1.get(1));
            
            Thread.sleep(18000);
            
            WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
            refresh.click();
            WebElement refresh1 = driver.findElement(By.xpath("//button[@id='refresh']"));
            refresh1.click();
            
            Thread.sleep(1000);
            WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
            driver.switchTo().frame(iframe);
            
            Thread.sleep(1000);
            try {
				
			
            WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
            if (otp1.isDisplayed()) {
                String text = otp1.getText();
                String otp = null;
                Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                Matcher matcher = pattern.matcher(text);
                if (matcher.find()) {
                    otp = matcher.group();
                }
                System.out.println("OTP2: " + otp);
                driver.switchTo().window(li1.get(0));
                driver.findElement(By.xpath("//input[@id='enterotp0']")).sendKeys(otp);
                driver.findElement(By.xpath("//button[text()=' Login ']")).click();
            }
            
            } catch (Exception e) {
				
            	 Thread.sleep(3000);
            	 
            	 try {
					
            		 driver.navigate().refresh();
            		 WebElement otp2 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
                     if (otp2.isDisplayed()) {
                         String text = otp2.getText();
                         String otp = null;
                         Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                         Matcher matcher = pattern.matcher(text);
                         if (matcher.find()) {
                             otp = matcher.group();
                         }
                         System.out.println("OTP2: " + otp);
                         driver.switchTo().window(li1.get(0));
                         driver.findElement(By.xpath("//input[@id='enterotp0']")).sendKeys(otp);
                         driver.findElement(By.xpath("//button[text()=' Login ']")).click();
                     }
            		 
				} catch (Exception e2) {
					
					
					 driver.findElement(By.xpath("(//div[@class='lmfd'])[2]")).click();
					
					 WebElement otp21 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
                     if (otp21.isDisplayed()) {
                         String text = otp21.getText();
                         String otp = null;
                         Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                         Matcher matcher = pattern.matcher(text);
                         if (matcher.find()) {
                             otp = matcher.group();
                         }
                         System.out.println("OTP2: " + otp);
                         driver.switchTo().window(li1.get(0));
                         driver.findElement(By.xpath("//input[@id='enterotp0']")).sendKeys(otp);
                         driver.findElement(By.xpath("//button[text()=' Login ']")).click();
                     }
					
				}
            	
            	
			}
            
            
            
            
            
        } catch (Exception e) {
            driver.navigate().to("https://aa-prod.onemoney.in/auth/login");
            WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(60));
            WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Login using mobile number']")));
            element2.click();
            element2.sendKeys("9003613136");
            driver.findElement(By.xpath("//button[contains(text(),'Send OTP')]")).click();
            Set<String> windowHandles1 = driver.getWindowHandles();
            ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
            driver.switchTo().window(li1.get(1));
            WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
            refresh.click();
            
            
            WebElement fg = driver.findElement(By.xpath("(//button[@class='lm'])[2]"));
            fg.click();
            WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
            driver.switchTo().frame(iframe);
            
           
            
            
            WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre)"));
            if (otp1.isDisplayed()) {
                String text = otp1.getText();
                String otp = null;
                Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
                Matcher matcher = pattern.matcher(text);
                if (matcher.find()) {
                    otp = matcher.group();
                }
                System.out.println("OTP2: " + otp);
                driver.switchTo().window(li1.get(0));
                driver.findElement(By.xpath("//input[@id='enterotp0']")).sendKeys(otp);
                driver.findElement(By.xpath("//button[text()=' Login ']")).click();
            }
        }
    }
    
    @When("User Select {string} One Money Account")
    public void user_select_one_money_account(String string) throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("(//div[@class='each__card cursor--pointer selected'])[1]"));
        
        try {
			
		
        if (element.isDisplayed()) {
            driver.findElement(By.xpath("(//div[contains(text(),'Select All')]//child::input)[1]")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("(//div[contains(text(),'"+string+"')]//ancestor::app-fi-small-card)[1]")).click();
            driver.findElement(By.xpath("//div[contains(text(),'Approve')]")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
        } 
        
        } catch (Exception e) {
			
		
        	 Thread.sleep(1000);
             driver.findElement(By.xpath("(//div[contains(text(),'B')]//ancestor::app-fi-small-card)[1]")).click();
             driver.findElement(By.xpath("//div[contains(text(),'Approve')]")).click();
             Thread.sleep(1000);
             driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
    
//            driver.findElement(By.xpath("(//div[contains(text(),'Select All')]//child::input)[1]")).click();
//            driver.findElement(By.xpath("(//div[contains(text(),'Bank')]//ancestor::app-fi-small-card)[1]")).click();
//            driver.findElement(By.xpath("//div[contains(text(),'Approve')]")).click();
//            Thread.sleep(1000);
//            driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
        } 
        
        
//        else {
//            WebElement element2 = driver.findElement(By.xpath("(//div[text()=' Add Accounts '])[1]"));
//            Actions s=new Actions(driver);
//            s.moveToElement(element2).perform();
//            s.click(element2).perform();
//            driver.findElement(By.xpath("//input[@class='FI__list__search--input mobile--hide']")).click();
//            driver.findElement(By.xpath("//input[@class='FI__list__search--input mobile--hide']")).sendKeys(string);
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//            js.executeScript("window.scrollBy(0,500);");
//            js.executeScript("window.scrollBy(0,500);");
//            driver.findElement(By.xpath("(//div[@class='fi__small__card--icon']//parent::section)[1]")).click();
//            driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
//            driver.findElement(By.xpath("//button[contains(text(),'Skip')]")).click();
//        }
    }
    
    @When("User Click The Protean OTP")
    public void user_click_the_protean_otp() throws InterruptedException {
        Set<String> windowHandles1 = driver.getWindowHandles();
        ArrayList<String> li1 = new ArrayList<String>(windowHandles1);
        driver.switchTo().window(li1.get(1));
        
        Thread.sleep(20000);
        
        WebElement refresh = driver.findElement(By.xpath("//button[@id='refresh']"));
        refresh.click();
        WebElement iframe = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
        driver.switchTo().frame(iframe);
        Thread.sleep(2000);
        WebElement otp1 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
        if (otp1.isDisplayed()) {
            String text = otp1.getText();
            String otp = null;
            Pattern pattern = Pattern.compile("\\b\\d{6}\\b");
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                otp = matcher.group();
            }
            driver.switchTo().defaultContent();
            if (otp==null) {
            	
            	Thread.sleep(2000);
                WebElement iframe1 = driver.findElement(By.xpath("//iframe[@id='ifinbox']"));
                driver.switchTo().frame(iframe1);
                driver.findElement(By.xpath("(//div[@class='lmfd'])[2]")).click();
                driver.findElement(By.xpath("(//div[@class='lmfd'])[2]")).click();
                driver.switchTo().defaultContent();
                WebElement iframe2 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                driver.switchTo().frame(iframe2);
                WebElement element = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
                String text11 = element.getText();
                String otp21 = null;
                Pattern pattern21 = Pattern.compile("\\b\\d{6}\\b");
                Matcher matcher1 = pattern21.matcher(text11);
                if (matcher1.find()) {
                    otp21 = matcher1.group();
                }
                System.out.println("OTP: " + otp21);
                driver.switchTo().window(li1.get(0));
                try {
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("window.scrollBy(0,500);");
                    js.executeScript("window.scrollBy(0,500);");
                    driver.findElement(By.xpath("//button[contains(text(),'Allow all')]")).click();
                    driver.findElement(By.xpath("//input[@id=':r0:']")).click();
                    driver.findElement(By.xpath("//input[@id=':r0:']")).sendKeys(otp21);
                    driver.findElement(By.xpath("//button[text()='Continue']")).click();
                } catch (Exception e) {
                	
                	Thread.sleep(3000);
                    WebElement refresh11 = driver.findElement(By.xpath("//button[@id='refresh']"));
                    refresh11.click();
                    WebElement iframe11 = driver.findElement(By.xpath("//iframe[@id='ifmail']"));
                    driver.switchTo().frame(iframe11);
                    WebElement otp11 = driver.findElement(By.xpath("//div[@id='mail']//child::pre"));
                    String text1 = otp11.getText();
                    String otp111 = null;
                    System.out.println(otp111);
                    Pattern pattern1 = Pattern.compile("\\b\\d{6}\\b");
                    Matcher matcher11 = pattern1.matcher(text1);
                    if (matcher11.find()) {
                        otp111 = matcher11.group();
                    }
                    driver.switchTo().defaultContent();
                    System.out.println("OTP: " + otp);
                    driver.switchTo().window(li1.get(0));
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("window.scrollBy(0,500);");
                    js.executeScript("window.scrollBy(0,500);");
                    driver.findElement(By.xpath("//button[contains(text(),'Allow all')]")).click();
                    driver.findElement(By.xpath("//input[@id=':r0:']")).click();
                    driver.findElement(By.xpath("//input[@id=':r0:']")).sendKeys(otp);
                    driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
                }
            } else if (otp!=null) {
                System.out.println("OTP: " + otp);
                driver.switchTo().window(li1.get(0));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("window.scrollBy(0,500);");
                js.executeScript("window.scrollBy(0,500);");
                driver.findElement(By.xpath("//button[contains(text(),'Allow all')]")).click();
                driver.findElement(By.xpath("//input[@id=':r0:']")).click();
                driver.findElement(By.xpath("//input[@id=':r0:']")).sendKeys(otp);
                driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
            }
        }
    }
    
    @When("User Click The Disable {string} Bank")
    public void user_click_the_disable_bank(String string) throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(120));
        WebElement element = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//p[text()='"+string+"']//ancestor::div)[6]//descendant::button")));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
        js.executeScript("arguments[0].click();", element);
        List<WebElement> elements = driver.findElements(By.xpath("(//p[text()='Yes Bank Ltd']//ancestor::div)[6]//descendant::button"));
        for (WebElement webElement : elements) {
            JavascriptExecutor js1 = (JavascriptExecutor) driver;
            js1.executeScript("arguments[0].scrollIntoView();", webElement);
            js1.executeScript("arguments[0].click();", webElement);
        }
    }
    
    @When("User Click The Contiune button in Bank Page")
    public void user_click_the_contiune_button_in_bank_page() throws InterruptedException, AWTException {
    	
        
    	 WebElement element1 = driver.findElement(By.xpath("//button[text()='Continue']"));
         JavascriptExecutor js1 = (JavascriptExecutor) driver;
            js1.executeScript("arguments[0].click();", element1);
		
           
 try {
        	   
        	  
        	   WebElement element11 = driver.findElement(By.xpath("//button[@class='MuiButtonBase-root mui-style-1d02hhm']"));
               Actions d=new Actions(driver);
               d.moveToElement(element11).perform();
               d.click(element11).perform();
			
		} catch (Exception e) {
			
			
		}
 
 
 
           
           try {
        	   
        	   driver.switchTo().defaultContent();
        	
        	   driver.findElement(By.xpath("//span[@class='MuiTouchRipple-root mui-style-w0pj6f']//parent::button")).click();
               
			
		} catch (Exception e) {
			
			Robot f=new Robot();
			
			f.keyPress(KeyEvent.VK_ENTER);
			f.keyRelease(KeyEvent.VK_ENTER);
			
			
		}
           
           
           
        
        WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Accept')]"));
        element.click();
        
        
        
        
        
    }
    
    
    
    @When("User Select The {string} button")
    public void user_select_the_button(String string) throws InterruptedException {
        try {
            driver.findElement(By.xpath("//a[contains(text(),'Proceed Anyway')]")).click();
        } catch (Exception e) {
            System.err.println("Name mismatch detected between PAN and Bank.");
        }
    }
    
    @When("User Add The {string} in Document Page")
	public void user_add_the_in_document_page(String string) throws InterruptedException {
		Thread.sleep(1000);
      
        
        switch (string) {
        
		case "Nominee 1":
			
			driver.findElement(By.xpath("(//label[contains(text(),'Aadhaar Number')])[1]//following-sibling::input")).sendKeys("830889536556");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Nominee')])[1]")).sendKeys("Miruthula K");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Mobile')])[1]")).sendKeys("6383265018");
			driver.findElement(By.xpath("//span[contains(text(),'Please Select')]//parent::span//following-sibling::span[@class='select2-selection__arrow']")).click();
			driver.findElement(By.xpath("(//li[contains(text(),'sister')])[1]")).click();
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Share')])[1]")).sendKeys("33.33");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'DD-MM-YYYY')])[1]")).sendKeys("21-01-2003");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Email')])[1]")).sendKeys("miruthula@gmail.com");
			driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
			driver.findElement(By.xpath("//button[contains(text(),'Add Nominee')]")).click();
			break;
			
           case "Nominee 2":
			
			driver.findElement(By.xpath("(//label[contains(text(),'Aadhaar Number')])[3]//following-sibling::input")).sendKeys("IBSPM7654R");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Nominee')])[2]")).sendKeys("Mukil");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Mobile')])[3]")).sendKeys("9791786548");
			driver.findElement(By.xpath("//input[@name='clientadrs2']//parent::label")).click();
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Address')])[3]")).sendKeys("Nehru street");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Pincode')])[3]")).sendKeys("600023");
			driver.findElement(By.xpath("//span[contains(text(),'Please Select')]//parent::span//following-sibling::span[@class='select2-selection__arrow']")).click();
			driver.findElement(By.xpath("(//li[contains(text(),'brother')])[1]")).click();
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Share')])[2]")).sendKeys("33.33");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'DD-MM-YYYY')])[3]")).sendKeys("17-03-2000");
			driver.findElement(By.xpath("(//input[contains(@placeholder,'Email')])[3]")).sendKeys("mukil@gmail.com");
			driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
			driver.findElement(By.xpath("//button[contains(text(),'Add Nominee')]")).click();
			
			break;
			
           case "Nominee 3":
   			
   			driver.findElement(By.xpath("(//label[contains(text(),'Aadhaar Number')])[5]//following-sibling::input")).sendKeys("987655678903");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Nominee')])[3]")).sendKeys("Sandeep");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Mobile')])[5]")).sendKeys("98654257875");
   			driver.findElement(By.xpath("//span[contains(text(),'Please Select')]//parent::span//following-sibling::span[@class='select2-selection__arrow']")).click();
   			driver.findElement(By.xpath("(//li[contains(text(),'spouse')])[1]")).click();
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Share')])[3]")).sendKeys("33.34");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'DD-MM-YYYY')])[5]")).sendKeys("01-01-2025");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Email')])[5]")).sendKeys("sandeep@gmail.com");
   			
   			driver.findElement(By.xpath("(//label[contains(text(),'Aadhaar Number')])[6]//following-sibling::input")).sendKeys("IGHNM8765R");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Guardian Name')])[3]")).sendKeys("vijay");
   			driver.findElement(By.xpath("(//label[contains(text(),'Mobile')]//following-sibling::input)[6]")).sendKeys("9863568901");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'DD-MM-YYYY')])[6]")).sendKeys("01-01-2007");
   			driver.findElement(By.xpath("(//input[contains(@placeholder,'Email')])[6]")).sendKeys("vijay@gmail.com");
   			
   			WebElement element = driver.findElement(By.xpath("//button[contains(text(),'Save')]"));
   			JavascriptExecutor js = (JavascriptExecutor) driver;
   	       js.executeScript("arguments[0].scrollIntoView();", element);
   	    Thread.sleep(1000);
   			
//   	    driver.findElement(By.xpath("//span[contains(text(),'Please Select')]//parent::span//following-sibling::span[@class='select2-selection__arrow']")).click();
//   	      Thread.sleep(1000);	
//   	    driver.findElement(By.xpath("(//li[contains(text(),'father')])[1]")).click();
//   			Thread.sleep(1000);
   			
   			driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
   			
   			
   			driver.findElement(By.xpath("(//button[contains(text(),'Next')])[1]")).click();
   			
   			Thread.sleep(1000);
   			
			
   			break;

		default:
			
			System.err.println("Invalid Your Condition");
			break;
		}
		
		
		
		Thread.sleep(1000);
		
	}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}