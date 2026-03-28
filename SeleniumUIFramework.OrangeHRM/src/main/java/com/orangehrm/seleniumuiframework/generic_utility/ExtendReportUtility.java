package com.orangehrm.seleniumuiframework.generic_utility;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtendReportUtility {
	
		static ExtentReports extent;

		public static ExtentReports getExtentInstance() {
			
			if(extent==null)
			{
				String timeStamp=new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
				
				ExtentSparkReporter spark=new ExtentSparkReporter("./Reports/test_result "+timeStamp+".html");
				
				//ReporterConfiguration
				spark.config().setReportName("OrangeHRM UI Automation Report");
				spark.config().setDocumentTitle("Test Results");
				
				extent=new ExtentReports();
				extent.attachReporter(spark);
				
				extent.setSystemInfo("Automation Tester", "Ragavi");
				extent.setSystemInfo("UI_Automation_Framework","Selenium+TestNG");
			}
			
			return extent;
		}
		

}