package HandlingDropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class LearningDeSelectedMethos {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);	
		
		Select sel =new Select(driver.findElement(By.id("select-multiple-native")));
		sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Solid Gold Petite Mi...");
		sel.selectByVisibleText("White Gold Plated Pr...");
		sel.selectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(2000);
		
		//deselect by index
		sel.deselectByIndex(6);
		Thread.sleep(2000);
		//deselect by value 
		sel.deselectByValue("John Hardy Women's Legends Naga Gold & Silver Dragon Station Chain Bracelet");
		Thread.sleep(2000);
		//deselect by Visible text
		sel.deselectByVisibleText("Solid Gold Petite Mi...");
		Thread.sleep(2000);
		//deselect by cointains visible text
		sel.deSelectByContainsVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(2000);
		
		// again selecting everything
		sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Solid Gold Petite Mi...");
		sel.selectByVisibleText("White Gold Plated Pr...");
		sel.selectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(2000);
		//deselecting all the values at once
		sel.deselectAll();	

	}
}


