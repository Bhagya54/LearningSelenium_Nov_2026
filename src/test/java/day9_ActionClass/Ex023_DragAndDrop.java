package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex023_DragAndDrop {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		WebElement sourceEle=driver.findElement(By.id("draggable"));
		WebElement destEle=driver.findElement(By.id("droppable"));
		Actions act=new Actions(driver);
		act.dragAndDrop(sourceEle, destEle).perform();
		WebElement droppedEle=driver.findElement(By.xpath("//div[@id='droppable']/p"));
		if(droppedEle.isDisplayed()) {
			System.out.println("Success");
		}
		else {
			System.out.println("Fail");
		}
	}

}
