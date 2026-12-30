package day13_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Ex046_Grouping {
	@Test(groups = {"regression","smoke"})
	public void hardAssert() {
		Assert.assertEquals(12, 13);
		Assert.assertTrue(false,"They are not matching");
		Assert.assertFalse(true,"They are matching");
	}
	
	@Test(groups = {"qa"})
	public void softAssert() {
		SoftAssert sAssert = new SoftAssert();
		sAssert.assertEquals(12, 13);
		sAssert.assertTrue(false,"They are not matching");
		sAssert.assertFalse(true,"They are matching");
		
		sAssert.assertAll();
	}
	
	@Test(groups = {"smoke"})
	public void verifyURL() {
		System.out.println("Testcase #2");
	}
}
