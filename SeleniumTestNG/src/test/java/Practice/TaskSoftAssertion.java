package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TaskSoftAssertion {
	WebDriver driver;

    @BeforeClass
    public void launchBrowser() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("https://opensource-demo.orangehrmlive.com/");
    }
    @Test
    public void logIn() {
    	driver.findElement(By.name("username")).sendKeys("Admin");
    	driver.findElement(By.name("password")).sendKeys("admin123");
    	driver.findElement(By.cssSelector("[type='submit']")).click();;
    }
	@Test
	public void testTitle() {
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String actualTitle=driver.getTitle();
		String expectedTitle="OrangeHM";
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualTitle, expectedTitle);
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Status:pass");
        }
        else {
        	System.out.println("Status:fail");  	
        }
		sa.assertAll();
		
	}

}