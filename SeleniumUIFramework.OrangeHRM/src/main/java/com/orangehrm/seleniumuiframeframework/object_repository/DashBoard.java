package com.orangehrm.seleniumuiframeframework.object_repository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;

public class DashBoard {
	
	WebDriver driver;
	public  DashBoard(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="PIM")
	private WebElement pimLink;
	
	@FindBy(linkText="Recruitment")
	private WebElement recruitmentLink;
	
	@FindBy(css="[class='oxd-userdropdown-tab']")
	private WebElement logoutDropDown;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;
	
	// moved here (only placement fix)
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profileIcon;

	@FindBy(linkText = "Logout")
	private WebElement logoutLink;
	
	
	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public void clickLogoutBtn() {
		getLogoutBtn().click();
	}

	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}

	public void clickRecruitmentLink() {
		getRecruitmentLink().click();
	}
	

	public WebElement getPimLink() {
		return pimLink;
	}

	public void ClickPimLink() {
		getPimLink().click();
	}

	public WebElement getLogoutDropDown() {
		return logoutDropDown;
	}

	public void clickLogoutDropDown() {
		getLogoutDropDown().click();
	}
	
	public void logout() {
		clickLogoutDropDown();
		clickLogoutBtn();
	}

	// moved outside (only placement fix)
	public void clickLogout() {
		profileIcon.click();
		logoutLink.click();
	}
}