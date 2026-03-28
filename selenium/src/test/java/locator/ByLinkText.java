package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByLinkText {
	
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	// Locate FB link by By.linkText() method
	driver.findElement(By.linkText("Facebook")).click();
	//2.Navigate to Google and click on GMail
	driver.get("https://www.google.com");
	Thread.sleep(3000);
	driver.findElement(By.linkText("Gmail")).click();
}
}
