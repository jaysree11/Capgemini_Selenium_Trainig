package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextFeild {
	
		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demo.automationtesting.in/Register.html");
			Thread.sleep(2000);
			// enter first name 
			WebElement firstname= driver.findElement(By.cssSelector("[placeholder='First Name']"));
			firstname.sendKeys("jaya");
			driver.findElement(By.cssSelector("[placeholder='Last Name']")).sendKeys("M");
			//clearing the first name 
			Thread.sleep(2000);
			firstname.clear();
			Thread.sleep(2000);
			firstname.sendKeys("sree");
			
			
		}

	}


