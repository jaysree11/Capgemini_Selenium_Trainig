package practice2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LaunchingBrowser {
	public static void main(String[] args) {
		
		//WebDriver driver=new ChromeDriver();
		//RemoteWebDriver driver=new RemoteDriver();
		//WebDriver driver=new EdgeDriver();
		//WebDriver driver=new FirefoxDriver();
		
		String Browser="Chrome";
		WebDriver driver=null;
		if(Browser.contains("chrome")) {
			driver=new ChromeDriver();
		}
		else if(Browser.contains("Firfox")) {
			driver=new FirefoxDriver();
		}
		else if(Browser.contains("Edge")) {
			driver=new EdgeDriver();
		}
	}
}                                 