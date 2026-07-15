package LearningTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class LearningHardAssert {
	
	
	@Test
	public void task1()
	{
		String exp_title = "selenium";
		String act_title = "selenium";
		
		int exp_width = 0;
		int act_width = 0;
		
		boolean exp_sts = true;
		boolean act_sts = true;
		
		if(exp_title.equals(act_title)) {
			System.out.println("pass");
		} 
		else {
			System.out.print("false");
		}
		
		Assert.assertEquals(act_width, exp_width);
		Assert.assertEquals(act_title, exp_title);
		Assert.assertEquals(act_sts, exp_sts);
	}
	
	@Test
	public void task2()
	{
		WebDriver driver = new ChromeDriver();
		SoftAssert soft = new SoftAssert();
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		//title
		String expect = "Swag Labs";
		String Actual = driver.getTitle();
		System.out.println(Actual);
		
		soft.assertEquals(Actual, expect);
		
		WebElement element = driver.findElement(By.name("user-name"));
		boolean displaysts = element.isDisplayed();
		boolean exp_sts = true;
		
		Assert.assertEquals(displaysts, exp_sts);
		Assert.assertTrue(displaysts);
		
		int expwidth = 292;
		int actwidth = element.getSize().getWidth();
		Assert.assertEquals(actwidth, expwidth);
	    soft.assertAll();
		driver.close();
	}
}