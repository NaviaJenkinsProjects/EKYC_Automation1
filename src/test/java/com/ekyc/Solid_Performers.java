package com.ekyc;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import io.cucumber.java.en.When;

public class Solid_Performers extends BaseClass {
	
	@When("User Navigate for Solidperformer and Check the {string} to Verify {string} Number")
	public void user_navigate_for_solidperformer_and_check_the_to_verify_number(String string, String string2) throws InterruptedException {
	    
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		try {
			
			Set<String> windows1 = driver.getWindowHandles();
			List<String> windowList = new ArrayList<>(windows1);
			int size = windows1.size();
	        System.out.println("Window count after opening Google: " + size);
	        
	        if (size<=2) {
	        	
	        	
	    		Set<String> windowHandles1 = driver.getWindowHandles();
	    		ArrayList<String> li1 = new ArrayList<String>(windowHandles1);

	    		

	    		driver.switchTo().window(li1.get(1));
	    		Thread.sleep(3000);
	    		
	    		 JavascriptExecutor js = (JavascriptExecutor) driver;
	    			js.executeScript("window.open()");

	    			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

	    			driver.switchTo().window(tabs.get(2));
	    			driver.get("https://account.solidperformers.com/auth/login");

				
				Thread.sleep(1000);
				Actions g=new Actions(driver);
				
				int size2 = windowList.size();
				System.out.println(size2);
		        System.out.println("Switched to window -> " + driver.getTitle());
		        Thread.sleep(2000);
				
				WebElement element = driver.findElement(By.xpath("//input[@name='email']"));
				g.moveToElement(element).perform();
				element.sendKeys("suseela@tradeplusonline.com");
				
				Thread.sleep(1000);
				
				WebElement element1 = driver.findElement(By.xpath("//input[@name='password']"));
				g.moveToElement(element1).perform();
				g.click(element1).perform();
				element1.sendKeys("SpNavia@Projects");
				
				Thread.sleep(1000);
				
				//WebElement element3 = driver.findElement(By.xpath("//button[contains(text(),'Sign in')]"));
				JavascriptExecutor js1 = (JavascriptExecutor) driver;
				js1.executeScript("window.scrollBy(0,500);");
				js.executeScript("window.scrollBy(0,500);");
				Thread.sleep(1000);
				js1.executeScript("window.scrollBy(0,500);");
				js.executeScript("window.scrollBy(0,500);");
				
				driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click(); 
				Thread.sleep(3000);
				
				WebElement element2 = driver.findElement(By.xpath("//div[text()='Lead']//parent::a"));
				g.moveToElement(element2).perform();
				g.click(element2).perform();
				Thread.sleep(1000);
				
				WebElement element21 = driver.findElement(By.xpath("//span[text()='Filter']"));
				g.moveToElement(element21).perform();
				g.click(element21).perform();
				Thread.sleep(1000);
				
				WebElement element11 = driver.findElement(By.xpath("//input[@placeholder='Search Term']"));
				g.moveToElement(element11).perform();
				g.click(element11).perform();
				element11.sendKeys(string2);
				
				Thread.sleep(1000);

				driver.findElement(By.xpath("//button[contains(text(),'Filter')]")).click();
				Thread.sleep(2000);
				
//				WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));
//				WebElement element7 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='table fixedheader table-striped']/tbody/tr[1]/td[7]")));
//				
//				if (element7.isDisplayed()) {
//					
//					driver.findElement(By.xpath("//table[@class='table fixedheader table-striped']/tbody/tr[1]/td[1]/child::input")).click();
//					Thread.sleep(1000);
//					
//					driver.findElement(By.xpath("//a[@id='trash']//child::i")).click();
//					Thread.sleep(1000);
//					
//					driver.findElement(By.xpath("//button[text()='Yes']")).click();
//					Thread.sleep(1000);
//					
//				}
				
				
				
			} else {
				
				System.out.println("Already Open for Solidperformers");
				
				
				Set<String> windows5 = driver.getWindowHandles();
				List<String> windowList5 = new ArrayList<>(windows5);
				driver.switchTo().window(windowList5.get(2));

			}
			
			
		} catch (Exception e) {
			
			driver.navigate().refresh();
			System.out.println("Hi");
		}
		
		
			try {
				
				driver.navigate().refresh();
				
				WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));
				WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='table fixedheader table-striped']/tbody/tr[1]/td[11]/span")));
				
				String text = element2.getText();
				String yellow = "\u001B[33m"; 
				System.out.println(yellow+"Solid Performers to Stage Result : "+text);
				
				if (string.equals(text)) {
					String k = "\u001B[35m";
					System.out.println(k+"Its Working Fine");
					
				} else {
					
					System.err.println("Value to Mismatch");

				}
				Set<String> windows11 = driver.getWindowHandles();
				List<String> windowList1 = new ArrayList<>(windows11);
				driver.switchTo().window(windowList1.get(0));
		        System.out.println("Back to  window -> " + driver.getTitle());
				
			} catch (Exception e) {
				
				Set<String> windows12 = driver.getWindowHandles();
				List<String> windowList2 = new ArrayList<>(windows12);
				//List<String> windowList = new ArrayList<>();
				driver.switchTo().window(windowList2.get(0));
		        System.out.println("Back to  window -> " + driver.getTitle());
			}
			
		
		Thread.sleep(2000);
		
		
	}
	
	@When("User Click The Next button in Document page")
	public void user_click_the_next_button_in_document_page() throws InterruptedException {
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//button[text()='Save']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@id='submitform']")).click();
		Thread.sleep(1000);
		
		
	}
	
	@When("User Click The {string} button in Document Page")
	public void user_click_the_button_in_document_page(String string) throws InterruptedException {
		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(text(),'Add Nominee')]")).click();
		Thread.sleep(1000);
		
	}
	
	
	@When("User Click The {string} button to Option")
	public void user_click_the_button_to_option(String string) throws InterruptedException {
	    
		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        driver.findElement(By.xpath("//a[text()='" + string + "']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@name='cameraConsent']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(text(),'Accept')]")).click();
		Thread.sleep(1000);
        
        
	}
	
	@When("User Scan The Bank Details to QR code")
	public void user_scan_the_bank_details_to_qr_code() throws InterruptedException {
	    
		Thread.sleep(1000);
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(1000);

		js.executeScript("window.scrollBy(0,500);");

		Thread.sleep(3000);
		
		WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofMinutes(4));

		// Wait until an element is visible
		WebElement element2 = wait1
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(text(),'Pan verified succesfully')]")));
        
//        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(140));
//        WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(text(),'Pan verified succesfully')]")));
        
        if (element2.isDisplayed()) {
        	
        	
        	Thread.sleep(1000);
    		//JavascriptExecutor js = (JavascriptExecutor) driver;
    		js.executeScript("window.scrollBy(0,500);");
    		Thread.sleep(1000);

    		js.executeScript("window.scrollBy(0,500);");
    		Thread.sleep(1000);
    		
    		js.executeScript("window.scrollBy(0,500);");
    		Thread.sleep(1000);

    		js.executeScript("window.scrollBy(0,500);");
    		Thread.sleep(1000);
			
		}
        
        
		Thread.sleep(1000);
		
		
		
	}
	
	@When("User Click The {string} button in Document Pages")
	public void user_click_the_button_in_document_pages(String string) throws InterruptedException {
	   
		Thread.sleep(1000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        try {
			
        	driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
    		Thread.sleep(1000);
    		
		} catch (Exception e) {
			
			driver.findElement(By.xpath("//button[contains(text(),'Save')]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//button[contains(text(),'Next')]")).click();
    		Thread.sleep(1000);
    		
			
		}
		
		
		//driver.findElement(By.xpath("//button[@id='submitform']")).click();
		//Thread.sleep(1000);
		
		
	}
	
	
	
	
	

}
