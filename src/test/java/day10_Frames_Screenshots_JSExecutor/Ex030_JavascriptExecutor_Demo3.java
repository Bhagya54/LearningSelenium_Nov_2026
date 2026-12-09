package day10_Frames_Screenshots_JSExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Ex030_JavascriptExecutor_Demo3 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.com/");
		
		
		WebElement international=driver.findElement(By.xpath("//a[text()='International']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)", international);
		international.click();

	}

}
