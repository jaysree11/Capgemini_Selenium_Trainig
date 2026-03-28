package com.orangehrm.seleniumuiframework.generic_utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	WebDriver driver;
	WebDriverWait wait;

	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
	}

	// Manage methods
	public void configMaximizedBrowser() {
		driver.manage().window().maximize();
	}

	public void configMinimizedBrowser() {
		driver.manage().window().minimize();
	}

	public void configFullscreenBrowser() {
		driver.manage().window().fullscreen();
	}

	public Dimension fetchBrowserSize() {
		Dimension dimension = driver.manage().window().getSize();
		return dimension;
	}

	public void configBrowserSize(int Width, int height) {
		driver.manage().window().setSize(new Dimension(Width, height));
	}

	public Point fetchBrowserCoordinates() {
		Point point = driver.manage().window().getPosition();
		return point;
	}

	public void configBrowserCoordinates(int x, int y) {
		driver.manage().window().setPosition(new Point(x, y));
	}

	// Navigate
	public void navigateToApplication(String fullUrl) {
		driver.navigate().to(fullUrl);
	}

	public void navigateForward() {
		driver.navigate().forward();
	}

	public void navigateBackward() {
		driver.navigate().back();
	}

	public void refreshCurrentPage() {
		driver.navigate().refresh();
	}

	public void enterUrl(String url) {
		driver.get(url);
	}

	public String fetchApplicationTitle() {
		String title = driver.getTitle();
		return title;
	}

	public String fetchApplicationUrl() {
		String url = driver.getCurrentUrl();
		return url;
	}

	public void closingBrowserTab() {
		driver.close();
	}

	public void closingBrowserWindow() {
		driver.quit();
	}

	// timeouts
	public void waitforElementsToLoad(long timeInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
	}

	public void waitTillTheElementisClickable(WebElement element, long maximumTimeToWait) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(maximumTimeToWait));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitTillTheElementisVisible(WebElement element, long maximumTimeToWait) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(maximumTimeToWait));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Popups
	public void clickOnAccept() {
		driver.switchTo().alert().accept();
	}

	public void clickOnDismiss() {
		driver.switchTo().alert().dismiss();
	}

	public void typeMessageInJavaScriptPopup(String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	public String fetchJavaScriptPopupMessage() {
		String message = driver.switchTo().alert().getText();
		return message;
	}

	// Child Window Switching
	public void windowSetting(String childApplicationTitle) {
		String parentId = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		childIds.remove(parentId);
		for (String child : childIds) {
			driver.switchTo().window(child);
			String title = driver.getTitle();
			if (title.contains(childApplicationTitle)) {
				break;
			}
		}
	}

	public void windowSettingByUrl(String childApplicationUrl) {
		String parentId = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		childIds.remove(parentId);
		for (String child : childIds) {
			driver.switchTo().window(child);
			String url = driver.getCurrentUrl();   // fixed variable name
			if (url.contains(childApplicationUrl)) {
				break;
			}
		}
	}

	// Frames
	public void switchToFrameByIndex(int indexNo) {
		driver.switchTo().frame(indexNo);
	}

	public void switchToFrameByIdOrName(String idOrNameValue) {
		driver.switchTo().frame(idOrNameValue);
	}

	public void switchToFrameByFrameElement(WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}

	public void switchBacktheControlToPreviousFrame() {
		driver.switchTo().parentFrame();
	}

	public void switchBacktheControlToMainFrame() {
		driver.switchTo().defaultContent();
	}
	
}