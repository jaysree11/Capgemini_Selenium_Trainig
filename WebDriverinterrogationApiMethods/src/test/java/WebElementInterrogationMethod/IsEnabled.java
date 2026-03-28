package WebElementInterrogationMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(1000);
		WebElement aboutlink=driver.findElement(By.id("navbarDropdown"));
		System.out.println("Name of my link is: "+aboutlink.getText());

    }
}