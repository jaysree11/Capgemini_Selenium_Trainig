package WebDriverInterrogationapiMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.getWindowHandle();
		driver.findElement(By.xpath("//a[.='Facebook']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[.='Twitter']")).click();
		Set<String> AllWindow=driver.getWindowHandles();
		
		for(String str:AllWindow) {
			driver.switchTo().window(str);
			System.out.println(driver.getTitle());
			System.out.println(str);
			Thread.sleep(3000);;
		}
	}

}