package Demo;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehrm.seleniumuiframeframework.object_repository.LogIn;
import com.orangehrm.seleniumuiframework.generic_utility.FileUtility;
import com.orangehrm.seleniumuiframework.generic_utility.WebDriverUtility;

public class LoginTest {
@Test
  public void login() throws IOException{
	ExtentReports extent =new ExtentReports();
	ExtentSparkReporter spark=new ExtentSparkReporter("./Reports/login_report.html");
	extent.attachReporter(spark);
	ExtentTest test=extent.createTest("Login Test");
	WebDriver driver=new ChromeDriver();
	WebDriverUtility wu=new WebDriverUtility(driver);
	FileUtility fu =new FileUtility();
	LogIn lp=new LogIn(driver);
	wu.configMaximizedBrowser();
    wu.waitforElementsToLoad(20);
    String urlPath=fu.getPropertyKeyvalue("url");
    String un=fu.getPropertyKeyvalue("username");
    String pass=fu.getPropertyKeyvalue("password");
    //Navigation to Application
    wu.navigateToApplication(urlPath);
    //test.log(Status.INFO, "Navigated to OrangeHRM LoginPage");
    test.info("Navigated to OrangeHRM LoginPage");
    lp.login(un,pass);
	test.log(Status.PASS, "Successfully logined");
	extent.flush();
  }
}