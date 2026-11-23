package day6_HandlingWebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ex010_HandlingDropDowns2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		WebElement lang = driver.findElement(By.id("searchLanguage"));
		Select langSelect=new Select(lang);
		//select by index
		langSelect.selectByIndex(2);
		Thread.sleep(2000);
		langSelect.selectByValue("bg");
		Thread.sleep(2000);
		langSelect.selectByContainsVisibleText("Deu");
		langSelect.selectByVisibleText("Deutsch");
		Thread.sleep(2000);
		
		
	}

}
