package Navigation;

import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationBackAndForth {
	
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//navigating to myntra
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		//navigating to bigbasket
		driver.get("https://www.bigbasket.com/");
		Thread.sleep(2000);
		

		//navigating to ajio
		driver.get("AfmBOooiDCZhtZMbwTSnrnExibls3t3RN_KMTzjEBkqOYwTDpaDfSslF");
		Thread.sleep(2000);
		
		//navigate to bigbasket ad verifying
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		//navigating to ajio and verifying
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		
	
}
}