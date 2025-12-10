package automationExercisePractice.TestComponents;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

import com.aventstack.extentreports.ExtentTest;

import automationExercisePractice.Utilities.ConfigFileReader;

@Listeners(TestListener.class)

public class BaseTest {
	
	ConfigFileReader rConfigFile = new ConfigFileReader();
	public static WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		
		String browserName = rConfigFile.getProperty("browser");
		
		if(browserName.equals("chrome")) {
			driver = new ChromeDriver();
			
		}else if(browserName.equals("firefox")) {
			driver = new FirefoxDriver();
		}else if(browserName.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
		
		String baseURL = rConfigFile.getProperty("baseURL");
		driver.get(baseURL);
	}
	
	protected ThreadLocal<ExtentTest> getExtentTest() {
		return TestListener.getTest();
	}
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//screenshots//" + testCaseName + System.currentTimeMillis() + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//screenshots//" + testCaseName + System.currentTimeMillis() + ".png";		
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	

}
