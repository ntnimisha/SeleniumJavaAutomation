package automationExercisePractice.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage {
	
	WebDriver cDriver;

	By enterAcctInfo = By.cssSelector("div[class='login-form'] h2:nth-child(1)");

	@FindBy(xpath = "//label[text()='Title']/parent::div//input[@value='Mr']")
	WebElement titleMr;

	@FindBy(xpath = "//label[text()='Title']/parent::div//input[@value='Mr']")
	WebElement titleMrs;

	@FindBy(css = "input[id='name']")
	WebElement newUserName;
	
}
