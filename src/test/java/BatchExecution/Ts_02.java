package BatchExecution;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import GenericLibrary.BaseConfig;

public class Ts_02 extends BaseConfig 
{
	
@Test

public void createContect() {
	WebElement contect = driver.findElement(By.xpath("//a[text()='Contects']"));
	contect.click();
	Reporter.log("creating Contect success");
	
}





}