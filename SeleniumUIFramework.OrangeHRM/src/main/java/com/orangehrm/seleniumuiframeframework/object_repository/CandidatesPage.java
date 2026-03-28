package com.orangehrm.seleniumuiframeframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class CandidatesPage {
	WebDriver driver;
	public CandidatesPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	//Add Button
	@FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary']")
	WebElement addButton;
	public WebElement getAddButton() {
		return addButton;
	}
	public void clickAddButton() {
		getAddButton().click();
	}
}