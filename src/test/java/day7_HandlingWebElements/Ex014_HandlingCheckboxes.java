package day7_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex014_HandlingCheckboxes {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ironspider.ca/forms/checkradio.htm");
		//WebElement ele=driver.findElement(By.xpath("(//div[@class='display'])[1]"));
		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@name='color']"));
	
		for(WebElement ele:checkboxes) {
			if(!ele.isSelected()) {
				System.out.println("Clicking on "+ele.getAttribute("value")+" color");
				ele.click();
			}
			
		}
		
	
	
	}

}
