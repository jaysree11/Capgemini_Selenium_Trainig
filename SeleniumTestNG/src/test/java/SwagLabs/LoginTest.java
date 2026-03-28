package SwagLabs;

import org.testng.annotations.Test;

import ObjectRepository_pageFactory.BaseClass;
import ObjectRepository_pageFactory.LoginPage;

public class LoginTest extends BaseClass {

	@Test
	public void login() {
		LoginPage lp = new LoginPage(d);
		lp.enterCredentials("standard_user", "secret_sauce");
		lp.clickLogin();
	}
};