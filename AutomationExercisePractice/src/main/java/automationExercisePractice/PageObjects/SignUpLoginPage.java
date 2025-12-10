package automationExercisePractice.PageObjects;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;

import automationExercisePractice.Utilities.BasePage;

public class SignUpLoginPage extends BasePage {

	WebDriver sDriver;

	By newUserTitle = By.cssSelector("div[class='signup-form'] h2");
	By loginAcctTitle = By.cssSelector("div[class='login-form'] h2");

	@FindBy(css = "input[name='name']")
	WebElement newUserName;

	@FindBy(css = "div[class='signup-form']  input[name='email']")
	WebElement newUserEmail;

	@FindBy(xpath = "//button[text()='Signup']")
	WebElement newUserSignUp;

	@FindBy(css = "div[class='login-form']  input[name='email']")
	WebElement loginAcctEmail;

	@FindBy(css = "div[class='login-form']  input[name='password']")
	WebElement loginAcctPassword;

	@FindBy(xpath = "//button[text()='Login']")
	WebElement acctLogin;

	By loginError = By.xpath("//div[@class='login-form']//p");
	By signUpError = By.xpath("//div[@class='signup-form']//p");

	public SignUpLoginPage(WebDriver driver) {
		super(driver);
		this.sDriver = driver;
		PageFactory.initElements(sDriver, this);
	}

	public EnterAcctInfoPage newUserDetailEnter(HashMap<String, String> map) {
		if (map.containsKey("name") && !map.get("name").isEmpty()) {
			newUserName.sendKeys(map.get("name"));
		}
		
		if(map.containsKey("emailAddress") && !map.get("emailAddress").isEmpty()) {
				newUserEmail.sendKeys(map.get("emailAddress"));
		}
		
		newUserSignUp.click();
		return new EnterAcctInfoPage(sDriver);	
		
	}
	
	public SignUpLoginPage newUserDetailEnterIncorrect(HashMap<String,String> map) {
		if(map.containsKey("name") && !map.get("name").isEmpty()) {
				newUserName.sendKeys(map.get("name"));
		}
		
		if(map.containsKey("emailAddress") && !map.get("emailAddress").isEmpty()) {
			newUserEmail.sendKeys(map.get("emailAddress"));
		}
		
		newUserSignUp.click();
		return this;
		
	}
	
	public MiscellaneousPageA loginAccount(HashMap<String,String> map) {
		if(map.containsKey("emailAddress") && !map.get("emailAddress").isEmpty()) {
				loginAcctEmail.sendKeys(map.get("emailAddress"));
		}
		
		if(map.containsKey("password") && !map.get("password").isEmpty()) {
				loginAcctPassword.sendKeys(map.get("password"));
		}
		
		acctLogin.click();
		return new MiscellaneousPageA(sDriver);
		
	}
	
	public String newUserSignUpTitle() {
		String text=verifyTextDisplayed(newUserTitle);
		return text;
	}
	
	public String loginAcctTitle() {
		String text=verifyTextDisplayed(loginAcctTitle);
		return text;
	}
	
	public String loginError() {
		String text=verifyTextDisplayed(loginError);
		return text;
	}
	
	public String signUpError() {
		String text=verifyTextDisplayed(signUpError);
		return text;
	}
	
}
