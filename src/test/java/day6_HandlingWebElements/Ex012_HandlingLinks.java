package day6_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex012_HandlingLinks {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		int noOfLinks=allLinks.size();
		System.out.println(noOfLinks);
		for(int i=0;i<noOfLinks;i++) {
			System.out.println(allLinks.get(i).getText());
		}
		
		driver.quit();
	}

}
