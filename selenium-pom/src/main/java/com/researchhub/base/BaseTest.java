package com.researchhub.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    protected static final Logger logger = Logger.getLogger(BaseTest.class.getName());
    protected static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:5173");

    @BeforeSuite
    public void setupSuite() throws IOException {
        new File("reports").mkdirs();
        new File("screenshots").mkdirs();
        new File("logs").mkdirs();

        // Configure file logging
        FileHandler fileHandler = new FileHandler("logs/test-execution.log", true);
        fileHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(fileHandler);

        // Configure Extent Reports
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
        spark.config().setTheme(Theme.STANDARD);
        spark.config().setDocumentTitle("Grishma - ResearchHub Automation Report");
        spark.config().setReportName("Selenium POM Test Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Project", "Grishma - ResearchHub");
        extent.setSystemInfo("Framework", "Selenium WebDriver + TestNG + POM");
        extent.setSystemInfo("Environment", BASE_URL);

        logger.info("ExtentReports and logging initialized.");
    }

    @BeforeMethod
    public void setupTest(Method method) {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,900");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);

        test = extent.createTest(method.getName());
        logger.info("Started test: " + method.getName());
    }

    @AfterMethod
    public void tearDownTest(ITestResult result) {
        String screenshotPath = captureScreenshot(result.getName());
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath("../" + screenshotPath);
            }
            logger.severe("Test FAILED: " + result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath("../" + screenshotPath);
            }
            logger.info("Test PASSED: " + result.getName());
        } else {
            test.log(Status.SKIP, "Test Skipped");
            logger.warning("Test SKIPPED: " + result.getName());
        }

        if (driver != null) {
            driver.quit();
        }
    }

    @AfterSuite
    public void tearDownSuite() {
        if (extent != null) {
            extent.flush();
            logger.info("ExtentReport flushed to reports/ExtentReport.html");
        }
    }

    public String captureScreenshot(String testName) {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String path = "screenshots/" + testName + "_" + timestamp + ".png";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
            logger.info("Screenshot saved: " + path);
            return path;
        } catch (Exception e) {
            logger.warning("Failed to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}
