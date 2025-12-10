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

public class TC_01 extends BaseTest {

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

	@Test(dataProvider = "getTestData", description="Test Case 1: Register User")
	public void TC_01_rEGuSER(HashMap<String, String> testData) {

		getExtentTest().get().info("Test Started");
		mainNav = new MainNav(driver);
		boolean checkA = mainNav.verifyCurrentPage("Home");
		Assert.assertTrue(checkA, "Verified Home page is visible and highlighted");

		signUpLoginPage = mainNav.clickTab("Signup / Login");
		boolean checkB = mainNav.verifyCurrentPage("Signup / Login");
		CustomAssert.softAssertTrue(sAssert, getExtentTest(), checkB, "Verified if Signup / Login page is highlighted");

		String newUserTitleCheck = signUpLoginPage.newUserSignUpTitle();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), newUserTitleCheck, "New User Signup!",
				"Verified if 'New User Signup!' is displayed");

		enterAcctInfoPage = signUpLoginPage.newUserDetailEnter(testData);
		String enterAcctInfoTitleCheck = enterAcctInfoPage.enterAcctInfoTitle();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), enterAcctInfoTitleCheck, "ENTER ACCOUNT INFORMATION",
				"Verified if 'ENTER ACCOUNT INFORMATION' is displayed");

		miscellaneousPageA = enterAcctInfoPage.enterAcctInfo(testData);
		String accountCreatedMsg = miscellaneousPageA.verifyAccountCreatedMsg();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), accountCreatedMsg, "ACCOUNT CREATED!",
				"Verified if 'Account Created!' is displayed");

		miscellaneousPageA.continueAcctCreatedButton();
		String loggedUser = mainNav.getLoggedInUser();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), loggedUser, "Logged in as " + testData.get("name"),
				"Verified logged username is correct");

		mainNav.clickTab("Delete Account");
		String accountDeletedMsg = miscellaneousPageA.verifyAccountDeletedMsg();
		CustomAssert.softAssertEquals(sAssert, getExtentTest(), accountDeletedMsg, "ACCOUNT DELETED!",
				"Verified if 'Account Deleted!' is displayed");

		miscellaneousPageA.continueAcctDeletedButton();

		getExtentTest().get().info("Test Completed");

		CustomAssert.assertAll(sAssert, getExtentTest());

	}
}
