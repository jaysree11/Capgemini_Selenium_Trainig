package WebDrivermethods;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);

		//Typing selenium in the search text field
		driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
		Thread.sleep(2000);

		// Click Google Search button
		driver.findElement(By.name("btnK")).click();
		Thread.sleep(2000);
		
		//Search in chatgpt
		driver.get("https://chatgpt.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("prompt-textarea")).sendKeys("Selenium definition",Keys.ENTER);
		Thread.sleep(1000);
		
		
		 // YouTube 
        driver.get("https://www.youtube.com");
        Thread.sleep(3000);
        driver.findElement(By.name("search_query")).sendKeys("Selenium tutorial", Keys.ENTER);
        Thread.sleep(3000);


        // Facebook (only typing, not login) 
        driver.get("https://www.facebook.com");
        Thread.sleep(2000);
        driver.findElement(By.id("email")).sendKeys("testuser");
        driver.findElement(By.id("pass")).sendKeys("password");
        Thread.sleep(2000);


        // LinkedIn
        driver.get("https://www.linkedin.com/login");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("testuser");
        driver.findElement(By.id("password")).sendKeys("password");
        Thread.sleep(2000);
        
        //  Amazon 
        driver.get("https://www.amazon.in");
        Thread.sleep(2000);
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile phone", Keys.ENTER);
        Thread.sleep(3000);

         //  Wikipedia 
        driver.get("https://www.wikipedia.org");
        Thread.sleep(2000);
        driver.findElement(By.id("searchInput")).sendKeys("Selenium software", Keys.ENTER);
        Thread.sleep(2000);
        
         // GeeksforGeeks
        driver.get("https://www.geeksforgeeks.org");
        Thread.sleep(3000);
        driver.findElement(By.name("s")).sendKeys("data structures", Keys.ENTER);
        Thread.sleep(3000);
        

         //  Twitter 
         driver.get("https://twitter.com/explore");
        Thread.sleep(4000);
        driver.findElement(By.name("q")).sendKeys("Selenium automation", Keys.ENTER);
        Thread.sleep(3000);


         // GitHub
        driver.get("https://github.com");
        Thread.sleep(3000);
        driver.findElement(By.name("q")).sendKeys("selenium", Keys.ENTER);
        Thread.sleep(3000);
		
     
         // Instagram 
         driver.get("https://www.instagram.com");
        Thread.sleep(4000);
        driver.findElement(By.name("username")).sendKeys("testuser");
        driver.findElement(By.name("password")).sendKeys("password");
        Thread.sleep(2000);
		
	}
}



