package utilities;



import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BaseTest {
	

	
	 protected WebDriver driver;
	    protected static ExtentReports extent;
	    protected static ExtentTest test;

	    @BeforeSuite
	    public void setupExtent() {
	        // Initialize extent report only once
	        extent = ExtentManager.getInstance();
	    }

	    @Parameters("browser")
	    @BeforeMethod
	    public void setUp(String browser, Method method) {
	        // Initialize driver
	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("firefox")) {
	            WebDriverManager.firefoxdriver().setup();
	            driver = new FirefoxDriver();
	        } else {
	            throw new IllegalArgumentException("Browser not supported: " + browser);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // Start test log in Extent Report
	        test = extent.createTest(method.getName() + " [" + browser + "]");

	        // Load Insurance Portal login page
	        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/login.html");
	    }

	    @AfterMethod
	    public void tearDown(ITestResult result) {
	        // Logging result in Extent Report
	        if (result.getStatus() == ITestResult.FAILURE) {
	            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());

	            String screenshotPath = takeScreenshot(result.getName());
	            test.addScreenCaptureFromPath(screenshotPath);

	        } else if (result.getStatus() == ITestResult.SUCCESS) {
	            test.log(Status.PASS, "Test Passed ");
	        } else if (result.getStatus() == ITestResult.SKIP) {
	            test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
	        }

	        if (driver != null) {
	            driver.quit();
	        }
	    }

	    @AfterSuite
	    public void tearDownExtent() {
	        if (extent != null) {
	            extent.flush(); // Generate the report
	        }
	    }

	    // Utility method for screenshots
	    public String takeScreenshot(String testName) {
	        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        String dest = System.getProperty("user.dir") + "/test-output/screenshots/" + testName + "_" + dateName + ".png";

	        try {
	            Files.copy(src.toPath(), new File(dest).toPath());
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        return dest;
	    }
	}
	
