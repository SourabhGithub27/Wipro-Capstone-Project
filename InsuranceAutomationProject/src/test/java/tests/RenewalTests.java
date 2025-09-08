package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class RenewalTests extends BaseTest {
	
	 @Test
	    public void renewPolicyTest() {
	        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/renewal.html");
	        driver.findElement(By.id("policyId")).sendKeys("12345");
	        driver.findElement(By.id("amount")).sendKeys("10000");
	        driver.findElement(By.xpath("//button[text()='Renew']")).click();

	        String msg = driver.findElement(By.id("message")).getText();
	        Assert.assertTrue(msg.contains("renewed successfully"),
	                "Renewal failed!");
	    }

}
