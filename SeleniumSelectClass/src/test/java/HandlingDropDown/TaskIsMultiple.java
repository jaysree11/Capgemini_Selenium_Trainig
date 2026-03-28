package HandlingDropDown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TaskIsMultiple {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/select-menu");

        // find all dropdowns with select tag
        List<WebElement> dropdowns = driver.findElements(By.tagName("select"));

        for(WebElement dd : dropdowns)
        {
            Select sel = new Select(dd);

            if(sel.isMultiple())
            {
                System.out.println("Dropdown is Multi Select");
            }
            else
            {
                System.out.println("Dropdown is Single Select");
            }
        }

        driver.quit();
    }
}