package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Ex026_GoogleSearch {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		//enter text - playwright 
		//keyDOWN - 3times
		//Enter key
		WebElement searchTxt=driver.findElement(By.name("q"));
		searchTxt.sendKeys("playwright");
		Actions act=new Actions(driver);
		Action sAct=act.moveToElement(searchTxt).click(searchTxt)
			.sendKeys(Keys.ARROW_DOWN)
			.sendKeys(Keys.ARROW_DOWN)
			.sendKeys(Keys.ARROW_DOWN)
			.sendKeys(Keys.ENTER)
			.build();
		
		sAct.perform();

	}

}
