package day12_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Ex038_TestNG_Annotations {
	/*
	 * Annotations 
	 * BeforeSuite 
	 * BeforeTest 
	 * BeforeClass 
	 * BeforeMethod TC#1 AfterMethod
	 * BeforeMethod TC#2 AfterMethod 
	 * AfterClass 
	 * AfterTest 
	 * AfterSuite
	 * 
	 */
	WebDriver driver;

	@BeforeClass
	public void setUp() {
		System.out.println("Before Class");
	}

	@AfterClass
	public void tearDown() {
		System.out.println("After Class");
	}

	@BeforeMethod
	public void openBrowser() {
		System.out.println("Before Method: Open the browser");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://google.com");
	}

	@AfterMethod
	public void closeBrowser() {
		System.out.println("After Method: Closing the browser");
		driver.close();
	}

	@Test
	public void verifyTitle() {
		System.out.println("Testcase #1:Title of the page:" + driver.getTitle());

	}

	@Test
	public void verifyURL() {
		System.out.println("Testcase #2:URL of the page:" + driver.getCurrentUrl());
	}

}
