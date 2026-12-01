package com.runner;


import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import com.baseclass.BaseClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

 
@RunWith(Cucumber.class)
@CucumberOptions(features={
		
		"E:\\Current Project\\Testing_EKYC\\Testing_NT\\src\\test\\java\\com\\feature\\One_Money.feature"
		//"E:\\Current Project\\Testing_EKYC\\Testing_NT\\src\\test\\java\\com\\feature\\Protean_Page.feature"
		//"D:\\Project\\Testing_NT\\src\\test\\java\\com\\feature\\ProteanPage_Nominee.feature"
		
		
},
                  glue ={"com.ekyc"} , dryRun = false,
                //tags="@tools2",
                  plugin = {"pretty",
                		  
                		  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                		  //"html:target/HtmlReports1/report.html",
                           //"json:target/JSONReports/report.json",
                           //"junit:target/JUnitReports/report.xml"
                		  })

public class EKYC_Runner {
	
	public static WebDriver driver;
	@BeforeClass
	public static void browserLaunch(){
		
		driver=BaseClass.launchBroswer("Chrome");
	}

}
