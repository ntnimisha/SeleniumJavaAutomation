package automationExercisePractice.TestComponents;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;

public class CustomAssert {

	public static void assertEquals(ThreadLocal<ExtentTest> test, String actual, String expected, String message) {
		try {
			Assert.assertEquals(actual, expected, message);
			test.get().pass("Pass: " + message + " | Expected: " + expected + " | Actual: " + actual);
		} catch (AssertionError e) {
			test.get().fail("Fail: " + message + " | Expected: " + expected + " | Actual: " + actual);
			throw e;
		}
	}

	public static SoftAssert softAssertEquals(SoftAssert s, ThreadLocal<ExtentTest> test, String actual, String expected,
			String message) {
		s.assertEquals(actual, expected, message);
		if (actual.equals(expected)) {
			test.get().pass("Pass: " + message + " | Expected: " + expected + " | Actual: " + actual);
		} else {
			test.get().fail("Fail: " + message + " | Expected: " + expected + " | Actual: " + actual);
		}
		return s;
	}

	public static SoftAssert softAssertTrue(SoftAssert s, ThreadLocal<ExtentTest> test, Boolean actual, String message) {
		s.assertTrue(actual, message);
		if (actual == true) {
			test.get().pass("Pass: " + message + " | Expected: True | Actual: " + actual);
		} else {
			test.get().fail("Fail: " + message + " | Expected: True | Actual: " + actual);
		}
		return s;
	}

	public static void assertAll(SoftAssert s, ThreadLocal<ExtentTest> test) {
		try {
			s.assertAll();
		} catch (AssertionError e) {
			test.get().fail("One or more soft assertions failed: " + e.getMessage());
		}
	}
	
	public void onSoftAssertFailScreenshot(ThreadLocal<ExtentTest> test) {
		//To write code
	}

}
