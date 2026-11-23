package day6_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ex011_HandlingDropDowns3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		WebElement lang = driver.findElement(By.id("searchLanguage"));
		
		
		//List<WebElement> allOptions=driver.findElements(By.tagName("option"));
		List<WebElement> allOptions=lang.findElements(By.tagName("option"));
		for(WebElement ele:allOptions) {
			System.out.println(ele.getText());
		}
	}

}
