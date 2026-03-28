package com.orangehrm.selenium.seleniumuiframework.PIM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.seleniumuiframework.generic_utility.BaseClass;
import com.orangehrm.seleniumuiframeframework.object_repository.DashBoard;
import com.orangehrm.seleniumuiframeframework.object_repository.PIMPage;
import com.orangehrm.seleniumuiframeframework.object_repository.TerminationPage;

public class TerminationTest extends BaseClass {
	@Test
	public void addTerminationTest()
	{
		DashBoard dp=new DashBoard(driver);
		PIMPage pim=new PIMPage(driver);
		TerminationPage tp=new TerminationPage(driver);
		SoftAssert sa=new SoftAssert();
		
		dp.ClickPimLink();
		pim.clickConfigurationDropDown();
		pim.clickTerminationReasonsLink();
		tp.clickAddButton();
		tp.addReason("Retirementtt");
		
		List<WebElement> listOfReasons=driver.findElements(By.xpath("//div[@class='oxd-table-row oxd-table-row--with-border']"));
		for(WebElement rea: listOfReasons)
		{
			String reason="Retirementtt";
			sa.assertTrue(rea.getText().contains(reason));
		}
		sa.assertAll();
	}
}