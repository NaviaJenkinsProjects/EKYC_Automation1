package com.runner;


import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.baseclass.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

 
@RunWith(Cucumber.class)
@CucumberOptions(features={
		
		
		
		 //"D:\\Project\\Testing_NT\\src\\test\\java\\com\\feature\\Re_Kyc.feature"
	     //"D:\\Project\\Testing_NT\\src\\test\\java\\com\\feature\\Re_Kyc_LIVE.feature"  
		//"D:\\Project\\Testing_NT\\src\\test\\java\\com\\feature\\Support.feature"
		
		

},
                  glue ={"com.stepdefinition"} , dryRun = false,
                //tags="@tools2",
                  plugin = {"pretty",
                		  
                		  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                		  //"html:target/HtmlReports1/report.html",
                           //"json:target/JSONReports/report.json",
                           //"junit:target/JUnitReports/report.xml"
                		  })
public class Runner {
	
	public static WebDriver driver;

	@BeforeClass
	public static void browserLaunch(){
		
		driver=BaseClass.launchBroswer("Chrome");
	}
}

