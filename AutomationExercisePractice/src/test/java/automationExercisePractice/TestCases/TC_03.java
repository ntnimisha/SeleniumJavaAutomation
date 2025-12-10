package automationExercisePractice.TestCases;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import automationExercisePractice.PageObjects.EnterAcctInfoPage;
import automationExercisePractice.PageObjects.MainNav;
import automationExercisePractice.PageObjects.MiscellaneousPageA;
import automationExercisePractice.PageObjects.SignUpLoginPage;
import automationExercisePractice.TestComponents.BaseTest;
import automationExercisePractice.TestComponents.CustomAssert;
import automationExercisePractice.Utilities.ExcelDataReader;

public class TC_03 extends BaseTest {

	MainNav mainNav;
	SignUpLoginPage signUpLoginPage;
	EnterAcctInfoPage enterAcctInfoPage;
	MiscellaneousPageA miscellaneousPageA;
	SoftAssert sAssert = new SoftAssert();
	
	String className = this.getClass().getSimpleName();

	@DataProvider(name = "getTestData")
	public Object[][] getData() {
		ExcelDataReader excelDataReader = new ExcelDataReader();
		HashMap<String, String> dataMap = excelDataReader.getDataMap(className);
		return new Object[][] { { dataMap } };
	}

	@Test(dataProvider = "getTestData")
	public void signUpTest(HashMap<String, String> testData) {

		getExtentTest().get().info("Test Started");
		mainNav = new MainNav(driver);
		boolean checkA = mainNav.verifyCurrentPage("Home");
		Assert.assertTrue(checkA, "Verified Home page is visible and highlighted");

		signUpLoginPage = mainNav.clickTab("Signup / Login");
		boolean checkB = mainNav.verifyCurrentPage("Signup / Login");
		CustomAssert.softAssertTrue(sAssert, getExtentTest(), checkB, "Verified if Signup / Login page is highlighted");

		String loginAcctTitleCheck = signUpLoginPage.loginAcctTitle();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), loginAcctTitleCheck, "Login to your account",
				"Verified if 'Login to your account' is displayed");

		miscellaneousPageA = signUpLoginPage.loginAccount(testData);

		String logginError = signUpLoginPage.loginError();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), logginError, "Your email or password is incorrect!",
				"Verified if 'Your email or password is incorrect!' error is displayed");

		getExtentTest().get().info("Test Completed");

		CustomAssert.assertAll(sAssert, getExtentTest());

	}
}
