package HandlingDropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LearningSelectClass {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000); 
		//locating the skills dropdown
		WebElement dropdown= driver.findElement(By.id("Skills"));
		//Making object of select class
		Select sel=new Select(dropdown);
		//calling select method
		///By index
		sel.selectByIndex(9); //at index 9 we have c it will be selected and displayed
		Thread.sleep(2000);
		//By value attribute
		sel.selectByValue("Data Analytics");//a we have c it will be selected and displayed
		Thread.sleep(2000);
		//By visible text
		sel.selectByVisibleText("Engineering");
		Thread.sleep(2000);
		///By contains visible text to click on javascript
		sel.selectByContainsVisibleText("script");
		Thread.sleep(2000);
		sel.selectByContainsVisibleText("va");
		Thread.sleep(2000);
		Thread.sleep(2000);
		sel.selectByContainsVisibleText("Client");
		
		//Fetching the options from the dropdown
		List<WebElement>allOpt=sel.getOptions();
		for(WebElement opt:allOpt) {
			System.out.println(opt.getText());

		}
	}
}