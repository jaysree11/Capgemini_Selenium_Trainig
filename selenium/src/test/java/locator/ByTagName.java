package locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByTagName {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//Locating all the links in the page by By.tagname() 
		List<WebElement> alllinks=driver.findElements(By.tagName("a"));
		//Fetch the name of each link
		for(WebElement link:alllinks) {
			System.out.println(link.getText());
			if(link.getText().contains("About")) {
				link.click();
				break;
			}
		}
}
}