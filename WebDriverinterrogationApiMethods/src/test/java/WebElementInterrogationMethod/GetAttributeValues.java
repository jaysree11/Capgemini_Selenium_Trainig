package WebElementInterrogationMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeValues {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//locating search text field
		WebElement search=driver.findElement(By.id("small-searchterms"));
		//fetch Attribute value for a static attribute
		System.out.println(search.getAttribute("id"));//id="small-searchterms"
		System.out.println(search.getDomAttribute("id"));//id="small-searchterms"
		System.out.println(search.getDomProperty("id"));//id="small-searchterms"
		
		//fetch Attribute value for a dynamic attribute
		System.out.println(search.getAttribute("value"));//value="Search store"
		System.out.println(search.getDomAttribute("value"));//value="Search store"
		System.out.println(search.getDomProperty("value"));//value="Search store"
		
		search.sendKeys("mobile");
		//typing mobile to change the data of value Attribute
		System.out.println(search.getAttribute("value"));//mobile
		System.out.println(search.getDomAttribute("value"));//value="Search store"
		System.out.println(search.getDomProperty("value"));//mobile
					
		
	}

}