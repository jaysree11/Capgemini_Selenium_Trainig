package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class ByCssSelector {
	@Test
	public void cssselector() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.get("https://www.youtube.com/");
		driver.findElement(By.name("search_query")).sendKeys("enna na seiven",Keys.ENTER);
}
}



