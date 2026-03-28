package com.orangehrm.seleniumuiframeframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.orangehrm.seleniumuiframework.generic_utility.ActionsHelper;

public class AddCandidatesPage {

	WebDriver driver;
	ActionsHelper ah;

	public AddCandidatesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		ah = new ActionsHelper(driver);
	}

	// Add Button
	@FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;

	// First Name
	@FindBy(name = "firstName")
	private WebElement firstNameTF;

	// Middle Name
	@FindBy(name = "middleName")
	private WebElement middleNameTF;

	// Last Name
	@FindBy(name = "lastName")
	private WebElement lastNameTF;

	// Vacancy DropDown
	@FindBy(xpath = "//label[text()='Vacancy']/../..//div[contains(@class,'oxd-select-text-input')]")
	private WebElement vacancyDropDown;

	// Email
	@FindBy(xpath = "//label[text()='Email']/../..//input")
	private WebElement emailTF;

	// Contact Number
	@FindBy(xpath = "//label[text()='Contact Number']/../..//input")
	private WebElement contactNumberTF;

	// Resume Upload
	@FindBy(xpath = "//input[@type='file']")
	private WebElement resumeFileUpload;

	// Date
	@FindBy(xpath = "//label[text()='Date of Application']/../..//input")
	private WebElement dateOfApplicationField;

	// Notes
	@FindBy(tagName = "textarea")
	private WebElement notesTA;

	// Keywords
	@FindBy(xpath = "//label[text()='Keywords']/../..//input")
	private WebElement keywordsTF;

	// Consent Checkbox
	@FindBy(xpath = "//label[contains(.,'Consent')]/preceding::input[@type='checkbox'][1]")
	private WebElement consentCheckBox;

	// Save Button
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement saveButton;

	// Cancel Button
	@FindBy(xpath = "//button[@type='button' and contains(.,'Cancel')]")
	private WebElement cancelButton;

	// ===================== Getter & Setter Methods =====================

	public void setFirstNameTF(String firstName) {
		firstNameTF.sendKeys(firstName);
	}

	public void setMiddleNameTF(String middleName) {
		middleNameTF.sendKeys(middleName);
	}

	public void setLastNameTF(String lastName) {
		lastNameTF.sendKeys(lastName);
	}

	public void clickVacancyDropDown() {
		vacancyDropDown.click();
	}

	public void setEmailTF(String email) {
		emailTF.sendKeys(email);
	}

	public void setContactNumberTF(String number) {
		contactNumberTF.sendKeys(number);
	}

	public void setResumeFileUpload(String filePath) {
		resumeFileUpload.sendKeys(filePath);
	}

	public void setDateOfApplicationField(String date) {
		dateOfApplicationField.sendKeys(date);
	}

	public void setNotes(String notes) {
		notesTA.sendKeys(notes);
	}

	public void setKeywordsTF(String keywords) {
		keywordsTF.sendKeys(keywords);
	}

	public void clickConsentCheckBox() {
		consentCheckBox.click();
	}

	public void clickSaveButton() {
		saveButton.click();
	}

	public void clickCancelButton() {
		cancelButton.click();
	}

	// ===================== Business Logic =====================

	public void addCandidateDetails(String firstName, String middleName, String lastName,
			String email, String contact, String filePath, String dateOfApplication) {

		setFirstNameTF(firstName);
		setMiddleNameTF(middleName);
		setLastNameTF(lastName);

		clickVacancyDropDown();
		ah.navigateDropdown(vacancyDropDown, 3); // selecting 3rd option

		setEmailTF(email);
		setContactNumberTF(contact);
		setResumeFileUpload(filePath);
		setDateOfApplicationField(dateOfApplication);

		clickConsentCheckBox();
		clickSaveButton();
	}
}
