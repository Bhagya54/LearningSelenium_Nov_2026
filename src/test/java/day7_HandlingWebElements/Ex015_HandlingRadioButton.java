package day7_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex015_HandlingRadioButton {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ironspider.ca/forms/checkradio.htm");
		List<WebElement> browserValues = driver.findElements(By.xpath("//input[@name='browser']"));
	
		browserValues.get(0).click();
	
	}

}
