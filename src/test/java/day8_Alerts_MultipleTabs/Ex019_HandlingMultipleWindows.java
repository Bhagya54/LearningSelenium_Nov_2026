package day8_Alerts_MultipleTabs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex019_HandlingMultipleWindows {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String parentWindowHandle=driver.getWindowHandle();
		System.out.println("Parent Window:"+parentWindowHandle);
		driver.findElement(By.partialLinkText("Meta Pay")).click();
		driver.findElement(By.partialLinkText("Meta Store")).click();
		Set<String> allWindows=driver.getWindowHandles();
		for(String win:allWindows) {
			if(!win.equals(parentWindowHandle)) {
				driver.switchTo().window(win);
				if(driver.getTitle().equals("Meta Pay | Meta")) {
					driver.findElement(By.linkText("Check availability")).click();
				}
				//System.out.println(driver.getCurrentUrl() + " " + driver.getTitle());
			}
			
		}
		
		
	}

}
