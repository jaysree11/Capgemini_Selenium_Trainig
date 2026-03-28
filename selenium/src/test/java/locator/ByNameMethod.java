package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByNameMethod {
	
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(4000);
	//Locating UserName textField
	driver.findElement(By.name("username")).sendKeys("Admin");
	//Locating Password textField
	driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
	//Navigating to Google
	driver.get("https://www.google.com/");
	//Locate the Search field
	driver.findElement(By.name("q"));
}
}