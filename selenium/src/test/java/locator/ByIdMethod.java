package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByIdMethod {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		//Typing Selenium in the search text field
		driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
		Thread.sleep(2000);
		// Click Google Search button
		driver.findElement(By.name("btnK")).click();
		Thread.sleep(2000);
		//Search in ChatGPT
		driver.get("https://chatgpt.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("prompt-textarea")).sendKeys("Selenium definition",Keys.ENTER);
		Thread.sleep(1000);
		driver.get("https://www.youtube.com/");
		driver.findElement(By.name("search_query")).sendKeys("enna naan seiven",Keys.ENTER);
		driver.get("https://www.amazon.com/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile phone");
		driver.get("https://web.whatsapp.com/");
		driver.findElement(By.id("wa-popovers-bucket"));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.id("input-search")).sendKeys("mobile");
		driver.get("https://twitter.com/login");
		driver.findElement(By.id("layers")).click();
		driver.get("https://www.swiggy.com/");
		driver.findElement(By.id("location")).sendKeys("Chennai");
	} 
}