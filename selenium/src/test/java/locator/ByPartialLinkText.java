package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByPartialLinkText {
	
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	// Locate Computers link by By.partaillinkText() method
	driver.findElement(By.partialLinkText("Computers")).click();
	// Go to FlipKart click on Login
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.partialLinkText("Login")).click();	
}
}