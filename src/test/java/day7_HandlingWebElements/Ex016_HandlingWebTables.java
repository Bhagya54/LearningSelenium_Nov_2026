package day7_HandlingWebElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex016_HandlingWebTables {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		List<WebElement> allRows=driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr"));
		int noOfRows=allRows.size();
		for(int r=1;r<=noOfRows;r++) {
			List<WebElement> allCols=driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+r+"]/td"));
			for(int c=1;c<=allCols.size();c++) {
				WebElement ele=driver.findElement(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr["+r+"]/td["+c+"]"));
				System.out.println(ele.getText());
			}
		}

	}

}
