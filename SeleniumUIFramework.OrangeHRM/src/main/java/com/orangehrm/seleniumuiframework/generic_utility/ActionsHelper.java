package com.orangehrm.seleniumuiframework.generic_utility;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class ActionsHelper {
		WebDriver driver;
		Actions act;
		public ActionsHelper(WebDriver driver)
		{
			this.driver=driver;
			this.act = new Actions(driver);
		}
		
		//Move To Element And Click
		public void clickOnElement(WebElement element)
		{
			act.moveToElement(element).click().perform();
		}
		//Navigate the drop down
		public void navigateDropdown(WebElement element,int downIndex)
		{
			act.click(element).pause(3000).perform();
			for(int i=0;i<downIndex; i++)
			{
				act.keyDown(Keys.DOWN).keyUp(Keys.DOWN).perform();
			}
			act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		}
		//Navigating
		public void typeAndSelectFromSuggestion(WebElement element, String text,long sec,int downIndex) {
	        act.sendKeys(element, text).pause(Duration.ofSeconds(sec)).perform();
	        //act.sendKeys(element, text).pause(Duration.ofSeconds(sec)).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
	        navigateDropdown(element, downIndex);
	    }
	}