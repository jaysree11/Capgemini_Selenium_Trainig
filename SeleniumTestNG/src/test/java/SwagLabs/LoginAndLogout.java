package SwagLabs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class LoginAndLogout {
	WebDriver driver;
	@Test(priority=1)
	public void logIn() {
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/?utm_source=chatgpt.com");
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
     	driver.findElement(By.name("password")).sendKeys("secret_sauce");
     	driver.findElement(By.id("login-button")).click();
     	System.out.println("Logged In successfully");
	}
	@Test(priority=2)
	public void logOut() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		System.out.println("Logged out successfully");		
	}


}