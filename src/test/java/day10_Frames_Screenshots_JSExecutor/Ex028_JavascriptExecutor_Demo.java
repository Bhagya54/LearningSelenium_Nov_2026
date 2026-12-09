package day10_Frames_Screenshots_JSExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex028_JavascriptExecutor_Demo {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");
		
		WebElement frame_Ele=driver.findElement(By.id("iframeResult"));
		//driver.switchTo().frame("iframeResult");
		//driver.switchTo().frame(0);
		driver.switchTo().frame(frame_Ele);
		//driver.findElement(By.xpath("//button[text()='Try it']")).click();
		driver.executeScript("myFunction()");

	}

}
