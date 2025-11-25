package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.utils.WaitUtils;

public class BasePage {

	protected WebDriver driver;
	protected WaitUtils wait;
	
	public BasePage() {
		this.driver = DriverManager.getDriver();
		this.wait = new WaitUtils(driver);
		PageFactory.initElements(driver,this);
	}
	
	public void click(WebElement element) {
		wait.waitForElementClickable(element);
		element.click();
	}
	
	public void type(WebElement element,String type) {
		wait.waitForElementVisible(element);
		element.clear();
		element.sendKeys(type);
	}
}
