package day9_ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex024_ContextClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://deluxe-menu.com/popup-mode-sample.html");
		WebElement sourceEle=driver.findElement(By.xpath("//table[1]/tbody/tr/td[3]/p[2]/img"));
		
		Actions act=new Actions(driver);
		act.contextClick(sourceEle).perform();
	}

}
