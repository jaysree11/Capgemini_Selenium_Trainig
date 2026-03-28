package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByXpath {
	
  public static void main(String[] args) throws InterruptedException {
	  WebDriver driver=new ChromeDriver();
	  
// 1.XPATH BY ATTRIBUTE
	  //FlipKart
	    driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@href='/aw-trend-base-at-store?param=987541&ctx=eyJjYXJkQ29udGV4dCI6eyJhdHRyaWJ1dGVzIjp7InRpdGxlIjp7Im11bHRpVmFsdWVkQXR0cmlidXRlIjp7ImtleSI6InRpdGxlIiwiaW5mZXJlbmNlVHlwZSI6IlRJVExFIiwidmFsdWVzIjpbIkZhc2hpb24iXSwidmFsdWVUeXBlIjoiTVVMVElfVkFMVUVEIn19fX19']")).click();
      //QSpiders DemoApp
        driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder=\"Username:\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("admin123");
		driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
		//Google
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@aria-label='Gmail ']")).click();
		//Amazon
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='nav-cart-count nav-cart-0 nav-progressive-attribute nav-progressive-content']")).click();
		//WhatsApp
		driver.get("https://web.whatsapp.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//ol[@id='link-device-instructions-list']")).click(); 
		
//2.XPATH BY TEXT
		driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[.='X Path']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[.='Login 3.0']")).click();
		
//3.XPATH BY CONTAINS
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Shopping cart')]")).click();	    
//4.XPATH BY STARTSWITH
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[starts-with(text(),'Digital downloads')]")).click();		
        //EBay
		driver.get("https://www.ebay.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[starts-with(text(),'Toys')]")).click();	
		
//5.XPATH BY ENDSWITH
		//WONT WORK FOR EXECUTION RARELY IT WORKS
		
//6.XPATH BY MULTIPLE ATTRIBUTES
        //EBay
		driver.get("https://www.ebay.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@href=\"https://www.ebay.com/b/Clothing-Shoes-Accessories/11450/bn_1852545\" and @class=\"vl-flyout-nav__link-container\"]")).click();
		//OrangeHRM
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button")).click();
		
//7.XPATH BY SURROUNDINGS
        driver.get("https://demowebshop.tricentis.com/");	
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[.='Build your own computer']/../..//input")).click();
      	driver.get("https://demoapps.qspiders.com/ui/duplicate?sublist=0&scenario=1");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//label[.='Samsung']/..//input[@type='checkbox']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//label[.=' RedMi ']/..//input[@type='checkbox']")).click();
        
//8.XPATH BY AXES
        	//Make My Trip     
	    //   WebDriver driver=new FirefoxDriver();
  //[Can't use Chrome so we are using FireFox]
				driver.get("https://www.makemytrip.com/");
				Thread.sleep(4000);
				driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
				Thread.sleep(3000);
			    driver.findElement(By.xpath("//img[@src='https://jsak.mmtcdn.com/pwa/platform-myra-ui/static/sub_icons/close-icon.png']")).click();
			    Thread.sleep(4000);
			    driver.findElement(By.xpath("//div[@class='minContainer']")).click();
			    Thread.sleep(4000);
				driver.findElement(By.xpath("//p[.='For Your Dream Europe Trip: Get Up to 40%OFF*']/parent::div/parent::div/parent::div/child::div[@class=\"sliderFoot\"]/child::div/child::a")).click();
				
	}
}