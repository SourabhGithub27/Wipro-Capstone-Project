package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;



public class PremiumTests extends BaseTest {
	
	 @Test
	    public void calculatePremiumTest() {
	        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/premium.html");
	        driver.findElement(By.id("coverage")).sendKeys("500000");
	        driver.findElement(By.id("age")).sendKeys("45");
	        driver.findElement(By.id("policyType")).sendKeys("Health");
	        driver.findElement(By.xpath("//button[text()='Calculate']")).click();

	        String result = driver.findElement(By.id("result")).getText();
	        Assert.assertTrue(result.contains("Expected Premium"),
	                "Premium not calculated properly!");
	    }

}

	