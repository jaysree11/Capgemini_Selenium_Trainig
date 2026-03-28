package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;
import org.testng.annotations.*;

public class HeadLess {

	WebDriver driver;

	@BeforeSuite
	public void beforesuite() {
		Reporter.log("Executing BeforeSuite", true);
	}

	@BeforeTest
	public void beforeTest() {
		Reporter.log("Executing BeforeTest", true);
	}

	@Parameters("browser")
	@BeforeClass
	public void beforeclass(String browser) {

		ChromeOptions copt = new ChromeOptions();
		copt.addArguments("--incognito");
		copt.addArguments("--headless");

		EdgeOptions eopt = new EdgeOptions();
		eopt.addArguments("--inprivate");
		eopt.addArguments("--headless");

		FirefoxOptions fopt = new FirefoxOptions();
		fopt.addArguments("--headless=new");
		fopt.addArguments("--private");

		Reporter.log("--Executing addToCartTest class--", true);

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(copt);
		} 
		else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver(fopt);
		} 
		else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver(eopt);
		} 
		else {
			System.out.println("Give proper browser name");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Test
	public void loginTest() {

		Reporter.log("Executing Test Method", true);

		driver.get("https://www.saucedemo.com/");

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}

	@AfterMethod
	public void afterMethod() {
		Reporter.log("Executing AfterMethod", true);
	}

	@AfterClass
	public void AfterClass() {
		driver.quit();
		Reporter.log("Executing AfterClass", true);
	}

	@AfterTest
	public void AfterTest() {
		Reporter.log("Executing AfterTest", true);
	}

	@AfterSuite
	public void AfterSuite() {
		Reporter.log("Executing AfterSuite", true);
	}
}




