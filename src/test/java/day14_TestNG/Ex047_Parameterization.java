package day14_TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
//If we want execute same testcase with multiple paramter values - Parameterization
public class Ex047_Parameterization {

	@Test
	@Parameters({"browserName","siteUrl"})
	public void openBrowser(String browser,String url) {
		System.out.println("Open the browser: " + browser);
		System.out.println("Navigate to the url: " + url);
	}
}
