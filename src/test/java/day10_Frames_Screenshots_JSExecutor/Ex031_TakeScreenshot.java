package day10_Frames_Screenshots_JSExecutor;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Ex031_TakeScreenshot {
	
	static WebDriver driver;
	static void takeScreenshot() throws IOException {
		Date d=new Date();
		String fileName=d.toString().replace(" ","_").replace(":","_")+".png";
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/screenshots/"+fileName);
		FileUtils.copyFile(src, dest);
	}
	
	static void takeElementScreenshot(WebElement ele) throws IOException {
		Date d=new Date();
		String fileName="Ele_"+d.toString().replace(" ","_").replace(":","_")+".png";
		File src = ele.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/screenshots/"+fileName);
		FileUtils.copyFile(src, dest);
	}
	
	static void takeFullPageScreenshot() throws IOException {
		Date d=new Date();
		String fileName="FullPage_"+d.toString().replace(" ","_").replace(":","_")+".png";
		File src =((FirefoxDriver) driver).getFullPageScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/screenshots/"+fileName);
		FileUtils.copyFile(src, dest);
	}
	

	public static void main(String[] args) throws IOException {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.com/");

		WebElement international = driver.findElement(By.xpath("//a[text()='International']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true)", international);
		international.click();

		takeScreenshot();
		takeFullPageScreenshot();

		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_submit_get");

		WebElement frame_Ele = driver.findElement(By.id("iframeResult"));
		// driver.switchTo().frame("iframeResult");
		// driver.switchTo().frame(0);
		driver.switchTo().frame(frame_Ele);
		WebElement tryIt = driver.findElement(By.xpath("//button[text()='Try it']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid green'", tryIt);

		takeScreenshot();
		
		takeElementScreenshot(tryIt);
	}

}
