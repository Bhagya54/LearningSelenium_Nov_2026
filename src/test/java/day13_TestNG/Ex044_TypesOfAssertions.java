package day13_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Ex044_TypesOfAssertions {
	//Hard Assert - It will terminate the program, if there is assertion failure
	//Soft Assert -  You can proceed with the further lines of code
	
	@Test
	public void hardAssert() {
		Assert.assertEquals(12, 13);
		Assert.assertTrue(false,"They are not matching");
		Assert.assertFalse(true,"They are matching");
	}
	
	@Test(groups = {"regression"})
	public void softAssert() {
		SoftAssert sAssert = new SoftAssert();
		sAssert.assertEquals(12, 13);
		sAssert.assertTrue(false,"They are not matching");
		sAssert.assertFalse(true,"They are matching");
		
		sAssert.assertAll();
	}
}
