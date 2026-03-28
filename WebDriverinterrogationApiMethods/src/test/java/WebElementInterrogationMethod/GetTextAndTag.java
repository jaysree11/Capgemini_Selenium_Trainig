package WebElementInterrogationMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextAndTag {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		Thread.sleep(2000);
		//locating about link
		WebElement aboutlink=driver.findElement(By.id("navbarDropdown"));
		System.out.println("Name of my link is: "+aboutlink.getText());
		//fetching the tagname
		System.out.println("The tagName is: "+aboutlink.getTagName());			
		
}
}