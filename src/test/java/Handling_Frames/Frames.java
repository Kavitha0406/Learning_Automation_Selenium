package Handling_Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
	
	
	
	public static void main(String [] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Admin/Downloads/EmbededWebpage.html");
		driver.switchTo().frame(1);
		WebElement Search= driver.findElement(By.id("small-searchterms"));
		Search.sendKeys("computer");
		
		//we use default context
		
		driver.switchTo().defaultContent();
		
		//we want to change the name
		WebElement name = driver.findElement(By.xpath("//input[@id='name']"));
		
		//Now clear the before name and add the new name
		name.clear();
		name.sendKeys("Kavitha");
		
		WebElement frame2 = driver.findElement()
	
	}

}
