package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex021_Slider {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/resources/demos/resizable/default.html");
		WebElement slideButton=driver.findElement(By.xpath("//div[@id='resizable']/div[3]"));
		Actions act = new Actions(driver);
		act.dragAndDropBy(slideButton,50,70).perform();
	}
}
