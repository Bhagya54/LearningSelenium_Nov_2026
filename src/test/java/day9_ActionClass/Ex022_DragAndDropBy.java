package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex022_DragAndDropBy {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/resources/demos/slider/default.html");
		WebElement slideButton=driver.findElement(By.xpath("//div[@id='slider']/span"));
		WebElement slider = driver.findElement(By.id("slider"));
		Dimension dim = slider.getSize();
		Actions act = new Actions(driver);
		act.dragAndDropBy(slideButton,dim.getWidth()/2,0).perform();
		act.dragAndDropBy(slideButton,-dim.getWidth()/4,0).perform();
	}
}
