package day11_ReadProperties_Log4j;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Ex035_ReadProperties_Selenium {
	
	static WebDriver driver;
	static FileInputStream fis;

	public static void main(String[] args) throws IOException {
		fis=new FileInputStream("./src/test/resources/properties/config.properties");
		Properties config=new Properties();
		config.load(fis);

		if(config.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(config.getProperty("browser").equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(config.getProperty("browser").equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(config.getProperty("implicitWait"))));
		driver.get(config.getProperty("siteurl"));
	
	
		fis=new FileInputStream("./src/test/resources/properties/or.properties");
		Properties or=new Properties();
		or.load(fis);
	
		driver.findElement(By.name(or.getProperty("Email_NAME"))).sendKeys("tester123@gmail.com");
		driver.findElement(By.xpath(or.getProperty("Pswd_XPATH"))).sendKeys("testing123");
		driver.findElement(By.xpath(or.getProperty("LoginBtn_XPATH"))).click();
	
	}

}
