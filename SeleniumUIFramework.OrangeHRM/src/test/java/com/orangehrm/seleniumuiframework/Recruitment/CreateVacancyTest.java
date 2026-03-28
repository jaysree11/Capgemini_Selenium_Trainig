package com.orangehrm.seleniumuiframework.Recruitment;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Reporter;

import com.aventstack.extentreports.model.Report;
import com.orangehrm.seleniumuiframeframework.object_repository.AddVacancyPage;
import com.orangehrm.seleniumuiframeframework.object_repository.RecruitmentPage;
import com.orangehrm.seleniumuiframeframework.object_repository.VacanciesPage;
import com.orangehrm.seleniumuiframework.generic_utility.ActionsHelper;
import com.orangehrm.seleniumuiframework.generic_utility.BaseClass;
import com.orangehrm.seleniumuiframework.generic_utility.ExcelUtility;
import com.orangehrm.seleniumuiframework.generic_utility.JavaUtility;

public class CreateVacancyTest extends BaseClass {
	@Test
	public void addVacancy() throws InterruptedException, EncryptedDocumentException, IOException
	{
		ExcelUtility eu=new ExcelUtility(); 
		RecruitmentPage rp=new RecruitmentPage(driver);
		VacanciesPage vp=new VacanciesPage(driver);
		AddVacancyPage addvp=new AddVacancyPage(driver);
		ActionsHelper actions = new ActionsHelper(driver);	
		JavaUtility ju=new JavaUtility();
		String random=ju.getRandomValue();
		SoftAssert sa=new SoftAssert();
		
		rp.clickRecruitmentLink();   
		rp.clickVacancies();
		vp.clickAddButton();
		
		eu.loadExcelFile("C:\\Users\\jayas\\OneDrive\\Desktop\\vacancies.xlsx", "AddVacancy");   // corrected path
		
		addvp.setVacancyNameTextField(eu.getDataFromSingleCell(1, 1)+random);
		 	
		actions.navigateDropdown(addvp.getJobTitle(), 2);
		
		addvp.setDescriptionTextField(eu.getDataFromSingleCell(1, 2));
		
		
		actions.typeAndSelectFromSuggestion(addvp.getHiringManagerTextField(), "Ra",4,1);
		
		addvp.setNoOfPositionsTextField(eu.getDataFromSingleCell(1, 3));
		addvp.getSaveBtn().click();   
		
		List<WebElement> validationVacancyName=driver.findElements(By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border']"));
		for(WebElement vacancyName:validationVacancyName) {
			String name=vacancyName.getText();
			sa.assertEquals(name,eu.getDataFromSingleCell(1, 3));
			if(name==eu.getDataFromSingleCell(1, 3)) {
				System.out.println("true");
			    Reporter.log("Test case status :pass",true);
			}else {
				System.out.println("fail");
				Reporter.log("Test case status: fail",true);
			}
		}
	}
}