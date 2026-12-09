package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Ex025_SeriesOfActions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement userName=driver.findElement(By.name("email"));
		Actions act=new Actions(driver);
		Action seriesOfActions = act.moveToElement(userName)
		.click(userName)
		.keyDown(Keys.SHIFT)
		.sendKeys("hello")
		.keyUp(Keys.SHIFT)
		.doubleClick(userName)
		.contextClick(userName)
		.build();
		
		seriesOfActions.perform();

	}

}
