package com.orangehrm.seleniumuiframework.generic_utility;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ListenersImplementation implements ITestListener{
	
	ExtentReports extent=ExtendReportUtility.getExtentInstance();
	ThreadLocal<ExtentTest> test=new ThreadLocal<>();
	WebDriver driver;
	
	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest et=extent.createTest(result.getMethod().getMethodName());
		test.set(et);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test Status: pass");		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.get().fail("Test Status: Fail");
		test.get().fail(result.getThrowable());
		Object obj=result.getInstance();
		BaseClass bsc=(BaseClass) obj;
		WebDriver driver=bsc.driver;
		ScreenshotUtility sc=new ScreenshotUtility();
		String path = sc.captureScreenshot(driver, result.getMethod().getMethodName());
		File file = new File(path);
		test.get().addScreenCaptureFromPath(file.getAbsolutePath());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip("Test Status : Skipped");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
