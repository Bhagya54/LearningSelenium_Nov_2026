package day11_ReadProperties_Log4j;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//sendkeys
//click
//select
public class Ex036_ReadProperties_Selenium2 {

	static WebDriver driver;
	static FileInputStream fis;
	static Properties config = new Properties();
	static Properties or = new Properties();
	static void type(String keyword, String value) {
		WebElement ele=null;
		if(keyword.endsWith("_NAME")) {
			ele=driver.findElement(By.name(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_XPATH")) {
			ele=driver.findElement(By.xpath(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_CSS")) {
			ele=driver.findElement(By.cssSelector(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_ID")) {
			ele=driver.findElement(By.id(or.getProperty(keyword)));
		}
		
		ele.sendKeys(value);
	}
	
	static void click(String keyword) {
		WebElement ele=null;
		if(keyword.endsWith("_NAME")) {
			ele=driver.findElement(By.name(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_XPATH")) {
			ele=driver.findElement(By.xpath(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_CSS")) {
			ele=driver.findElement(By.cssSelector(or.getProperty(keyword)));
		}
		else if(keyword.endsWith("_ID")) {
			ele=driver.findElement(By.id(or.getProperty(keyword)));
		}
		
		ele.click();
	}

	

	public static void main(String[] args) throws IOException {
		fis = new FileInputStream("./src/test/resources/properties/config.properties");
		
		config.load(fis);

		if (config.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (config.getProperty("browser").equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (config.getProperty("browser").equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Integer.parseInt(config.getProperty("implicitWait"))));
		driver.get(config.getProperty("siteurl"));

		fis = new FileInputStream("./src/test/resources/properties/or.properties");
		
		or.load(fis);

		type("Email_NAME", "tester123@gmail.com");
		type("Pswd_XPATH", "tester123");
		click("LoginBtn_XPATH");
//		driver.findElement(By.name(or.getProperty("Email_NAME"))).sendKeys("tester123@gmail.com");
//		driver.findElement(By.xpath(or.getProperty("Pswd_XPATH"))).sendKeys("testing123");
//		driver.findElement(By.xpath(or.getProperty("LoginBtn_XPATH"))).click();

	}

}
