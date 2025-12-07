package com.Narendra.OrangeHRMLogInExtentReports;

import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class JPetStoreLogin {
	WebDriver driver;
	ExtentReports extent;
	ExtentTest test;

	@BeforeSuite
	public void reportSetup() {
		String path = System.getProperty("user.dir") + "/reports/JpetStoreExtent.html";
		ExtentSparkReporter spark = new ExtentSparkReporter(path);
		extent = new ExtentReports();
		extent.attachReporter(spark);

		extent.setSystemInfo("Author", "B Narendra");
	}

	@AfterMethod
	public void testResult(ITestResult result) {
		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "TestCase is passed.");
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, "TestCase is failed.");
		} else {
			test.log(Status.SKIP, "TestCase Skipped.");
		}

	}

	@BeforeMethod
	public void setup(Method method) {
		test = extent.createTest(method.getName());
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		test.log(Status.INFO, "Navigating to JPetstore website");
		driver.get("https://petstore.octoperf.com/actions/Account.action?signonForm=");
	}

	@Test
	public void loginTest() throws InterruptedException {

		test.log(Status.INFO, "Entering the username");
		driver.findElement(By.name("username")).sendKeys("j2ee");

		test.log(Status.INFO, "First clearing the text field and then entering the password");
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("j2ee");

		test.log(Status.INFO, "Clicking thelogin button");
		driver.findElement(By.name("signon")).click();

		test.log(Status.INFO, "Validating the url");
		boolean isLoggedIn = driver.getPageSource().contains("Sign Out");
		Assert.assertTrue(isLoggedIn, "Login failed on JPetStore website!");
	}

	@AfterSuite
	public void tearDown() {
		driver.quit();
		extent.flush();
	}
}
