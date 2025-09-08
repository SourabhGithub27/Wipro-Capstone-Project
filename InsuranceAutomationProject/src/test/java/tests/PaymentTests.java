package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class PaymentTests extends BaseTest {
	
	@Test
    public void successfulPaymentTest() {
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/payment.html");
        driver.findElement(By.id("policyId")).sendKeys("12345");
        driver.findElement(By.id("card")).sendKeys("4111111111111111");
        driver.findElement(By.id("cvv")).sendKeys("123");
        driver.findElement(By.id("amount")).sendKeys("5000");
        driver.findElement(By.xpath("//button[text()='Pay']")).click();

        String msg = driver.findElement(By.id("message")).getText();
        Assert.assertTrue(msg.contains("successful"),
                "Payment not processed!");
    }

    @Test
    public void failedPaymentTest() {
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/payment.html");
        driver.findElement(By.id("policyId")).sendKeys("12345");
        driver.findElement(By.id("card")).sendKeys("5111111111111111");
        driver.findElement(By.id("cvv")).sendKeys("123");
        driver.findElement(By.id("amount")).sendKeys("5000");
        driver.findElement(By.xpath("//button[text()='Pay']")).click();

        String msg = driver.findElement(By.id("message")).getText();
        Assert.assertTrue(msg.contains("failed"),
                "Invalid card not handled!");
    }

}
