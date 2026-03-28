package com.orangehrm.seleniumuiframeframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VacanciesPage {
	WebDriver driver;

	public VacanciesPage(WebDriver driver) {
		this.driver = driver;   // fixed
		PageFactory.initElements(driver,this);
	}

	@FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;

	public WebElement getAddButton() {
		return addButton;
	}

	public void clickAddButton() {
		getAddButton().click();
}
}