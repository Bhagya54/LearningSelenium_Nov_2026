package day12_TestNG;

import org.testng.annotations.Test;

//default priority - 0
public class Ex042_Priority {

	@Test(priority = 0)
	public void doUserReg() {
		System.out.println("User Registration");
	}

	@Test
	public void doLogin() {
		System.out.println("Login");
	}
	
	@Test(priority=-7)
	public void addToCart() {
		System.out.println("Add to cart");
	}
	
}
