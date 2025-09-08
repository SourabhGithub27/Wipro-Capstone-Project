package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class ClaimsTests extends BaseTest {
	
	@Test
    public void submitClaimTest() {
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/claims.html");
        driver.findElement(By.id("policyId")).sendKeys("12345");
        driver.findElement(By.id("claimAmount")).sendKeys("25000");
        driver.findElement(By.id("reason")).sendKeys("Medical Emergency");
        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        String msg = driver.findElement(By.id("message")).getText();
        Assert.assertTrue(msg.contains("Claim submitted successfully"),
                "Claim submission failed!");
    }

}
