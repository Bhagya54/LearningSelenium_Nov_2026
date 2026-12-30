package day13_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Ex045_DependOnMethod {

	@Test(groups = {"regression"})
	public void doUserReg() {
		Assert.assertEquals(12,13);
		System.out.println("User Reg successful");
	}
	
	@Test(dependsOnMethods = {"doUserReg","xyz"},groups = {"smoke"})
	public void doUserLogin() {
		Assert.assertEquals(12,12);
		System.out.println("User Login successful");
	}
	
	@Test
	public void xyz() {
		System.out.println("xyz");
	}
	
}
