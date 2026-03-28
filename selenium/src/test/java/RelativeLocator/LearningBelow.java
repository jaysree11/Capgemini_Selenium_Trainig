package RelativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class LearningBelow {
	public static void main(String[] args) throws InterruptedException {
//		//Launching the browser
//		WebDriver driver=new ChromeDriver();
//		//Navigation to demo web shop
//		driver.get("https://demowebshop.tricentis.com/");
//		//wait statement to allow the web page to load properly 
//		//along with all the web elements
//		Thread.sleep(2000);
//		//typing computers in the search text feild
//		WebElement search=driver.findElement(By.id("small-searchterms"));
//		search.sendKeys("Computers");
//		//using Relative locator to locate the search button
//		Thread.sleep(2000);
//		WebElement searchBtn = driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(search));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(search)).click();
//		
		

		WebDriver driver = new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("Arthi");
		Thread.sleep(2000);
		
		WebElement email = driver.findElement(RelativeLocator.with(By.tagName("input")).below(name));
		email.sendKeys("arthi123@gmail.com");
		Thread.sleep(2000);
		
		WebElement pass = driver.findElement(RelativeLocator.with(By.tagName("input")).below(email));
		pass.sendKeys("123456");
		Thread.sleep(2000);
		
		driver.findElement(RelativeLocator.with(By.tagName("button")).below(pass)).click();
	}        
}
