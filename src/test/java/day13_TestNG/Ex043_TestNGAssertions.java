package day13_TestNG;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class Ex043_TestNGAssertions {

	@Test(groups = {"smoke","sanity"})
	public void doLogin() {
		String actualTitle="Google";
		String expectedTitle="Gmail";
		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@Test(groups = {"smoke"})
	public void doUserLogin() {
		String actualTitle="Gmail";
		String expectedTitle="Gmail";
		System.out.println("User Reg");
		Assert.assertTrue(actualTitle.equals(expectedTitle),"Title is not matched");
	}
	
	@Test
	public void doUserLoginFail() {
		String actualTitle="Gmail";
		String expectedTitle="Gmail";
		System.out.println("User Reg");
		Assert.assertFalse(actualTitle.equals(expectedTitle),"Title is matched");
	}
	
	@Test
	public void doFail() {
		Assert.fail("Intentianal Failure");
	}
	
	@Test
	public void doSkip() {
		throw new SkipException("Intentianal Skip");
	}
}
