package automationExercisePractice.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automationExercisePractice.Utilities.BasePage;

public class MiscellaneousPageA extends BasePage {

	WebDriver driver;
	
	By accountCreatedText =  By.xpath("//h2/b");
	
	By accountDeletetedText  =  By.xpath("//h2/b");

	@FindBy(xpath = "//a[@data-qa='continue-button']")
	WebElement continueAcctCreatedButton;
	
	@FindBy(xpath = "//a[text()='Continue']")
	WebElement continueAcctDeletedButton;


	public MiscellaneousPageA(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String verifyAccountCreatedMsg() {
		String text = verifyTextDisplayed(accountCreatedText);
		return text;
	}

	public void continueAcctCreatedButton() {
		continueAcctCreatedButton.click();
	}
	
	public void continueAcctDeletedButton() {
		continueAcctDeletedButton.click();
	}
	
	public String verifyAccountDeletedMsg() {
		String text = verifyTextDisplayed(accountDeletetedText);
		return text;
	}

}
