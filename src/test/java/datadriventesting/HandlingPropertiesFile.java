package datadriventesting;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPropertiesFile {
	
	public static void main(String[] args) throws Throwable
	{
		
		
		//Steps to fetch data
		FileInputStream fis = new FileInputStream("./src/test/resources/commondataSd.properties");
		
		//2.
		Properties prop_obj = new Properties();
		
		//3.
		prop_obj.load(fis);
		
		//4.
		String data1 = prop_obj.getProperty("url");
		String dta2 = prop_obj.getProperty("username");
		String deta3 = prop_obj.getProperty("password");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver. manage().timeouts().implicitlyWait(Duration.ofSeconds(20l));
		
		
		
		
		
		
	}

	

}
