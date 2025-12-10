package automationExercisePractice.PageObjects;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import automationExercisePractice.Utilities.BasePage;

public class EnterAcctInfoPage extends BasePage {

	WebDriver eDriver;

	By enterAcctInfo = By.cssSelector("div[class='login-form'] h2:nth-child(1)");

	@FindBy(xpath = "//label[text()='Title']/parent::div//input[@value='Mr']")
	WebElement titleMr;

	@FindBy(xpath = "//label[text()='Title']/parent::div//input[@value='Mr']")
	WebElement titleMrs;

	@FindBy(css = "input[id='name']")
	WebElement newUserName;

	@FindBy(css = "input[id='email']")
	WebElement newUserEmail;

	@FindBy(css = "input[id='password']")
	WebElement newUserPassword;

	@FindBy(id = "days")
	WebElement dobDay;

	@FindBy(id = "months")
	WebElement dobMonth;

	@FindBy(id = "years")
	WebElement dobYear;

	@FindBy(name = "newsletter")
	WebElement newsletterCheck;

	@FindBy(xpath = "//input[@id='first_name']")
	WebElement addressFirstName;

	@FindBy(xpath = "//input[@id='last_name']")
	WebElement addressLastName;

	@FindBy(id = "company")
	WebElement addressCompany;

	@FindBy(id = "address1")
	WebElement address1;

	@FindBy(id = "address2")
	WebElement address2;

	@FindBy(xpath = "//select[@id='country']")
	WebElement addressCountry;

	@FindBy(name = "state")
	WebElement addressState;

	@FindBy(name = "city")
	WebElement addressCity;

	@FindBy(id = "zipcode")
	WebElement addressZipCode;

	@FindBy(id = "mobile_number")
	WebElement addressMobNumber;

	@FindBy(xpath = "//button[text()='Create Account']")
	WebElement createAccountButton;

	public EnterAcctInfoPage(WebDriver driver) {
		super(driver);
		this.eDriver = driver;
		PageFactory.initElements(eDriver, this);
	}

	public MiscellaneousPageA enterAcctInfo(HashMap<String, String> map) {
		if (map.containsKey("title") && !map.get("title").isEmpty()) {
			if (map.get("title").equals("Mr")) {
				titleMr.click();
			} else if (map.get("title").equals("Mrs")) {
				titleMrs.click();
			}

		}

		if (map.containsKey("password") && !map.get("password").isEmpty()) {
			newUserPassword.sendKeys(map.get("password"));

		}

		if (map.containsKey("dob") && !map.get("dob").isEmpty()) {
			String[] date = map.get("dob").split("-");
			selectOptionByText(dobDay, date[0]);
			selectOptionByText(dobMonth, date[1]);
			selectOptionByText(dobYear, date[2]);

		}

		if (map.containsKey("signUpNewsLetter") && !map.get("signUpNewsLetter").isEmpty()) {
			if (map.get("signUpNewsLetter") == "yes") {
				newsletterCheck.click();
			}
		}

		if (map.containsKey("specialOffer") && !map.get("specialOffer").isEmpty()) {
			if (map.get("specialOffer") == "yes") {
				newsletterCheck.click();
			}
		}

		if (map.containsKey("addressFirstName") && !map.get("addressFirstName").isEmpty()) {

			addressFirstName.sendKeys(map.get("addressFirstName"));
		}

		if (map.containsKey("addressLastName") && !map.get("addressLastName").isEmpty()) {
			addressLastName.sendKeys(map.get("addressLastName"));
		}

		if (map.containsKey("addressCompany") && !map.get("addressCompany").isEmpty()) {
			addressCompany.sendKeys(map.get("addressCompany"));
		}

		if (map.containsKey("address") && !map.get("address").isEmpty()) {
			address1.sendKeys(map.get("address"));
		}

		if (map.containsKey("address2") && !map.get("address2").isEmpty()) {
			address2.sendKeys(map.get("address2"));

		}

		if (map.containsKey("addressCountry") && !map.get("addressCountry").isEmpty()) {
			selectOptionByText(addressCountry, map.get("addressCountry"));
		}

		if (map.containsKey("addressState") && !map.get("addressState").isEmpty()) {
			addressState.sendKeys(map.get("addressState"));
		}

		if (map.containsKey("addressCity") && !map.get("addressCity").isEmpty()) {
			addressCity.sendKeys(map.get("addressCity"));

		}

		if (map.containsKey("addressZipCode") && !map.get("addressZipCode").isEmpty()) {

			addressZipCode.sendKeys(map.get("addressZipCode"));

		}

		if (map.containsKey("addressMobNumber") && !map.get("addressMobNumber").isEmpty()) {
			addressMobNumber.sendKeys(map.get("addressMobNumber"));

		}

		createAccountButton.click();
		return new MiscellaneousPageA(eDriver);

	}

	public String enterAcctInfoTitle() {
		String text = verifyTextDisplayed(enterAcctInfo);
		return text;
	}

}
