package day8_Alerts_MultipleTabs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex018_Alerts_Prompt {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement alertBox=driver.findElement(By.xpath("//button[contains(text(),'alert box')]"));
		alertBox.click();
		Alert al=driver.switchTo().alert();
		String alertText=al.getText();
		System.out.println("Alert Text: "+ alertText);
		
		al.accept();

	}

}
