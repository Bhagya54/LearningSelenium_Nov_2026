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

public class Ex033_TakeScreenshot2 {
	
	static WebDriver driver;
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
		
		takeFullPageScreenshot();
		
	}

}
