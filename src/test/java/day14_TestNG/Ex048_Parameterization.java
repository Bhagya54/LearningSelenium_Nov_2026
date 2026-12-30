package day14_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Ex048_Parameterization {
	
	WebDriver driver;

	@Test
	@Parameters({"browserName","siteUrl"})
	public void testCase1(String browser,String url) {
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.get(url);
		System.out.println("Navigated to the url:" + url + " on " + browser);
	}
}
