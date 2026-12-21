package day11_ReadProperties_Log4j;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
/*
 * 1. Add the log4j maven dependency
 * 2. Created a log4j.properties file(configuration)
 * 3. Logger log = Logger.getLogger(<<class>>)
 * 4. PropertyConfigurator.configure(fis)
 * 5. log.info/log.error
 */
public class Ex037_Log4jDemo {
	static Logger log;
	static FileInputStream fis;
	static Properties config = new Properties();
	static Properties or = new Properties();
	static WebDriver driver;

	public static void main(String[] args) throws IOException {
		log = Logger.getLogger(Ex037_Log4jDemo.class);
		fis = new FileInputStream("./src/test/resources/properties/log4j.properties");
		PropertyConfigurator.configure(fis);
		log.info("Test Execution started");

		fis = new FileInputStream("./src/test/resources/properties/config.properties");
		config.load(fis);
		log.info("Config properties file has been loaded");

		if (config.getProperty("browser").equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			log.info("Chrome browser has been launched");
		} else if (config.getProperty("browser").equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			log.info("Firefox browser has been launched");
		} else if (config.getProperty("browser").equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
			log.info("Edge browser has been launched");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Integer.parseInt(config.getProperty("implicitWait"))));
		driver.get(config.getProperty("siteurl"));
		log.info("Navigated to the url:" + config.getProperty("siteurl"));

		fis = new FileInputStream("./src/test/resources/properties/or.properties");
		or.load(fis);
		log.info("OR properties file has been loaded");

		type("Email_NAME", "tester123@gmail.com");
		type("Pswd_XPATH", "tester123");
		click("LoginBtn_XPATH");

	}

	static void type(String keyword, String value) {
		WebElement ele = null;
		try {
		if (keyword.endsWith("_NAME")) {
			ele = driver.findElement(By.name(or.getProperty(keyword)));
		} else if (keyword.endsWith("_XPATH")) {
			ele = driver.findElement(By.xpath(or.getProperty(keyword)));
		} else if (keyword.endsWith("_CSS")) {
			ele = driver.findElement(By.cssSelector(or.getProperty(keyword)));
		} else if (keyword.endsWith("_ID")) {
			ele = driver.findElement(By.id(or.getProperty(keyword)));
		}

		ele.sendKeys(value);
		log.info("Entered value into the text field: " + keyword + " value as: " + value);
		}
		catch (Exception e) {
			log.error("Unable to enter value into the text field: " + keyword + " value as: " + value);
		}
		}

	static void click(String keyword) {
		WebElement ele = null;
		try {
		if (keyword.endsWith("_NAME")) {
			ele = driver.findElement(By.name(or.getProperty(keyword)));
		} else if (keyword.endsWith("_XPATH")) {
			ele = driver.findElement(By.xpath(or.getProperty(keyword)));
		} else if (keyword.endsWith("_CSS")) {
			ele = driver.findElement(By.cssSelector(or.getProperty(keyword)));
		} else if (keyword.endsWith("_ID")) {
			ele = driver.findElement(By.id(or.getProperty(keyword)));
		}

		ele.click();
		log.info("Clicked on field: " + keyword);
		}
		
		catch (Exception e) {
			log.error("Unable to click on the field:" + keyword + " error: " + e.getMessage());
		}
		
	}

}
