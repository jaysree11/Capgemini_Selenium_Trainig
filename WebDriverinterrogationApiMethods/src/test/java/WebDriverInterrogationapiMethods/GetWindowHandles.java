package WebDriverInterrogationapiMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandles {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		Thread.sleep(2000);
		
		//fetching the window Id of the parent window
		String parentId= driver.getWindowHandle();
		System.out.println("This is the window Id of parent window:"+parentId);
		
		//click on a tab to get child window popup and printing it
		driver.findElement(By.xpath("//h2[.='Watches']/..//button")).click();
		Thread.sleep(2000);
		Set<String> allWindowIds= driver.getWindowHandles();
		System.out.println("window Ids both parent and child window: "+allWindowIds);
		
		//Removing parent id from all windows ids
		allWindowIds.remove(parentId);
		
		//child id is still in set<string>
		System.out.println(allWindowIds);
		
		//fetching the child Id out of the collection
		for(String string: allWindowIds) {
			System.out.println("window Id of Child Window: "+string);
		}
		Thread.sleep(2000);
		driver.quit();		

}
}