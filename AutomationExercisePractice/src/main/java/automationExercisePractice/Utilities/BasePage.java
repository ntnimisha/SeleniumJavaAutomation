package automationExercisePractice.Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;

public class BasePage {
	
	public WebDriver driver;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void selectOptionByText(WebElement selectField,String value) {
		Select s = new Select(selectField);
		s.selectByVisibleText(value);
	}
	
	public String verifyTextDisplayed(By element) {
		String text=null;
		if(driver.findElements(element).size()==1) {
			text = driver.findElement(element).getText();
		}
		return text;
	}
	

}
