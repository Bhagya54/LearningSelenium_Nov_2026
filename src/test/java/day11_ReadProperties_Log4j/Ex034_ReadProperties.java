package day11_ReadProperties_Log4j;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Ex034_ReadProperties {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/properties/config.properties");
		Properties config=new Properties();
		config.load(fis);
		
		System.out.println(config.getProperty("browser"));//chrome
		System.out.println(config.getProperty("siteurl"));//https://facebook.com
	}

}
