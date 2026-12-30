package day14_TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Ex049_Parameteriztion_DataProvider {

	
	@Test(dataProvider = "dp")
	public void doLogin(String uname,String pswd) {
		System.out.println("Login with username:" + uname  + " password as: " + pswd);
	}
	
	@DataProvider(name="dp")
	public Object[][] getData(){
		Object[][] data=new Object[3][2];
		data[0][0] = "tester1@gmail.com";
		data[0][1] = "password1";
		
		data[1][0] = "tester2@gmail.com";
		data[1][1] = "password2";
		
		data[2][0] = "tester3@gmail.com";
		data[2][1] = "password3";
		
		return data;
	}
	
	
	
}
