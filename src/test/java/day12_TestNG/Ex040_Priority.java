package day12_TestNG;

import org.testng.annotations.Test;

public class Ex040_Priority {

	@Test(priority = -111)
	public void doUserReg() {
		System.out.println("User Registration");
	}

	@Test(priority = -21)
	public void doLogin() {
		System.out.println("Login");
	}
}
