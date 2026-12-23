package day12_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex038_UsingMain {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://google.com");
		if(driver.getTitle().equals("Google")) {
			System.out.println("Title not matched");
		}
		else {
			System.out.println("Title did not match");
		}

	}

}
