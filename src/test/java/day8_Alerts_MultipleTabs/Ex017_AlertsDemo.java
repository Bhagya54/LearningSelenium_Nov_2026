package day8_Alerts_MultipleTabs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex017_AlertsDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("const elements = document.getElementsByClassName('adsbygoogle adsbygoogle-noablate'); while (elements.length > 0) elements[0].remove()");
		driver.findElement(By.xpath("//div[@class='tabpane pullleft']/ul/li[3]")).click();
		
		WebElement alertBox=driver.findElement(By.xpath("//button[contains(text(),'prompt box')]"));
		alertBox.click();
		Alert al=driver.switchTo().alert();
		String alertText=al.getText();
		System.out.println("Alert Text: "+ alertText);
		al.sendKeys("Alerts Demo");
		al.accept();

	}

}
