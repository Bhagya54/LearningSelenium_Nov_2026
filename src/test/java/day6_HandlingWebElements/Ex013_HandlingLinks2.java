package day6_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex013_HandlingLinks2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		WebElement block=driver.findElement(By.cssSelector("nav.other-projects"));
		List<WebElement> allLinks = block.findElements(By.tagName("a"));
		int noOfLinks=allLinks.size();
		System.out.println(noOfLinks);
		for(WebElement ele:allLinks) {
			System.out.println(ele.getText());
		}
		
		driver.quit();
	}

}
