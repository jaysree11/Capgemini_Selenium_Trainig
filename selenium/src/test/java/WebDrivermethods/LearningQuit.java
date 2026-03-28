//6.quit method

package WebDrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningQuit {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//clicking on FB in the follow us section
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(2000);
		
		//clicking on twitter in the follow us section
		driver.findElement(By.linkText("Twitter")).click();
		driver.quit();
		//driver.close();
	}

}
