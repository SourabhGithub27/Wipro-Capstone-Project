package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;



public class LoginTests extends BaseTest {
	
	
	
	@Test(priority = 1)
    public void validLoginTest() {
		
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/login.html");
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Assert.assertTrue(driver.getTitle().contains("Dashboard"),
                "Valid login failed!");
        
    }

    @Test(priority = 2)
    public void invalidLoginTest() {
    	
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/login.html");
        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        String error = driver.findElement(By.id("error")).getText();
        Assert.assertTrue(error.contains("Invalid"), "Error message not shown!");
       
    }

}
