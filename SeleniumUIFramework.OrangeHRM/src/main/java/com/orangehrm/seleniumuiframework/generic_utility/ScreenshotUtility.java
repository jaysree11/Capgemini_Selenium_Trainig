package com.orangehrm.seleniumuiframework.generic_utility;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	
	public String captureScheenshot(WebDriver driver,String testName) {
		
		   //Creating a method for timestrap
		   String timestamp=new SimpleDateFormat("yyyy-mm-dd[hh-mm-ss]").format(new Date());
		   String path="./Reports/"+testName+""+timestamp+".png";
		   TakesScreenshot ts=(TakesScreenshot)driver;
		   File temp =ts.getScreenshotAs(OutputType.FILE);
		   try {
		   File perm =new File(path);
		   FileHandler.copy(temp, perm);
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
		   return path;
	   }
	   //Capture web element
	   public String captureScreenshot(WebElement element,String testName) {
		   String timestamp=new SimpleDateFormat("yyyy-mm-dd[hh-mm-ss]").format(new Date());
		   String path="./Reports/"+timestamp+".png";
		   File temp =element.getScreenshotAs(OutputType.FILE);
		   try {
		   File perm =new File(path);
		   FileHandler.copy(temp, perm);
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
		   return path;
	   }
	   public String captureScreenshot(WebDriver driver, String testName) 
		{
			String timeStamp=new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
			String path="./Reports/"+testName+" "+timeStamp+".png";
			TakesScreenshot ts=(TakesScreenshot) driver;
			File temp=ts.getScreenshotAs(OutputType.FILE);
			try
			{
				File perm=new File(path);
				FileHandler.copy(temp, perm);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
//			File perm=new File(path);
//			FileHandler.copy(temp, perm);
			return path;
		}
		//capture web element
		public String captureScreenshot1(WebElement element, String testName) 
		{
			String timeStamp=new SimpleDateFormat("yyyy-MM-dd[hh-mm-ss]").format(new Date());
			String path="./Reports/"+testName+" "+timeStamp+".png";
			File temp=element.getScreenshotAs(OutputType.FILE);
			try
			{
				File perm=new File(path);
				FileHandler.copy(temp, perm);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			return path;
		}
	

}
