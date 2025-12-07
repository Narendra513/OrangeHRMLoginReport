package com.Narendra.OrangeHRMLogInExtentReports;

import static org.testng.Assert.assertTrue;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LogInOrangeHRM {
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;

	@BeforeSuite
	public void startReport() {

		String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";

		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

		extent = new ExtentReports();
		extent.attachReporter(spark);

		extent.setSystemInfo("Author", "Narendra");
	}

	@BeforeMethod
	public void setup(Method method) {

		test = extent.createTest(method.getName());

		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Test
	public void orangeHRMLoginTestValid() {

		test.log(Status.INFO, "Launching OrangeHRM Login Page");
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		test.log(Status.INFO, "Entering Username");
		driver.findElement(By.name("username")).sendKeys("Admin");

		test.log(Status.INFO, "Entering Password");
		driver.findElement(By.name("password")).sendKeys("admin123");

		test.log(Status.INFO, "Clicking Login Button");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		test.log(Status.INFO, "Validating URL");
		assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}

	@Test
	public void orangeHRMLoginTestInValid() {

		test.log(Status.INFO, "Launching OrangeHRM Login Page");
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		test.log(Status.INFO, "Entering Username");
		driver.findElement(By.name("username")).sendKeys("Admin123");

		test.log(Status.INFO, "Entering Password");
		driver.findElement(By.name("password")).sendKeys("admin123456");

		test.log(Status.INFO, "Clicking Login Button");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		test.log(Status.INFO, "Validating URL");
		assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "Test Passed");
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
		} else if (result.getStatus() == ITestResult.SKIP) {
			test.log(Status.SKIP, "Test Skipped");
		}

		driver.quit();
	}

	@AfterSuite
	public void endReport() {
		extent.flush();
	}
}
