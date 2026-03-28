package Demo;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.orangehrm.seleniumuiframeframework.object_repository.DashBoard;
import com.orangehrm.seleniumuiframeframework.object_repository.LogIn;
import com.orangehrm.seleniumuiframework.generic_utility.ScreenshotUtility;
import com.orangehrm.seleniumuiframework.generic_utility.WebDriverUtility;

public class CaptureScreenshot {
	@Test
     public void screenShot() throws IOException, InterruptedException {
    	 WebDriver driver=new ChromeDriver();
    	 WebDriverUtility wu=new WebDriverUtility(driver);
    	 LogIn lp=new LogIn(driver);
    	 DashBoard dsp=new DashBoard(driver);
    	 ScreenshotUtility su=new ScreenshotUtility();
    	 //Creating a method for time strap
    	 String timestamp=new SimpleDateFormat("yyyy-mm-dd[hh-mm-ss]").format(new Date());
    	 wu.configMaximizedBrowser();
    	 wu.waitforElementsToLoad(20);
    	 wu.navigateToApplication("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	 lp.login("Admin", "admin123");
    	 Thread.sleep(3000);
    	 //Capture the screenshot of Home Page
    	// TakesScreenshot ts=(TakesScreenshot)driver;
    	 //File temp=ts.getScreenshotAs(OutputType.FILE);
    	 //File perm=new File("./Reports/dashboard.png");
    	// FileHandler.copy(temp, perm);
    	 //Capture the screenshot of web element
    	// WebElement recruitmentLink=dsp.getRecruitmentLink();
    	 //File tempsrc = recruitmentLink.getScreenshotAs((OutputType.FILE));
    	// File permTrg=new File("./Reports/recruitment"+testName+"timestamp+".png");
    	 //FileHandler.copy(tempsrc, permTrg);
     //Capture the screenshot of Home Page
    	 su.captureScheenshot(driver,"DashBoardPage");
    	 //Capture the sceenshot of webelement
    	 su.captureScreenshot(dsp.getRecruitmentLink(), "recruitment");
     }
}