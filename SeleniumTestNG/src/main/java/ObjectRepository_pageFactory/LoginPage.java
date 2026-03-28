package ObjectRepository_pageFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	// Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="user-name")
	WebElement userName;

	@FindBy(id="password")
	WebElement password;

	@FindBy(id="login-button")
	WebElement loginBtn;

	// Business logic
	public void enterCredentials(String un, String pwd) {
		userName.sendKeys(un);
		password.sendKeys(pwd);
	}

	public void clickLogin() {
		loginBtn.click();
	}
}