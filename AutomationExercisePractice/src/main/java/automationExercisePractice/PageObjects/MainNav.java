package automationExercisePractice.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MainNav {

	WebDriver driver;
	
	By loggedInUser = By.xpath("//ul[@class='nav navbar-nav']//li[10]/a");
	

	public MainNav(WebDriver mDriver) {
		driver = mDriver;
	}

	public boolean verifyCurrentPage(String tab) {
		String highlight = driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[normalize-space()='" + tab + "']")).getAttribute("style");
		String titleColour = highlight.split("[:;]")[1].trim();
		boolean check = false;
		if (titleColour.equalsIgnoreCase("orange")) {
			check = true;
		}
		return check;

	}

	public SignUpLoginPage clickTab(String tab) {
		driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//a[normalize-space()='" + tab + "']")).click();
		return new SignUpLoginPage(driver);
	}
	
	public String getLoggedInUser() {
		String loggedUser = driver.findElement(loggedInUser).getText();
		return loggedUser;
	}
	
	

}
