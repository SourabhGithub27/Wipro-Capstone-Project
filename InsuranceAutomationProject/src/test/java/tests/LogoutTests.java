package tests;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.BaseTest;

public class LogoutTests extends BaseTest {
	
	 @Test
	    public void testLogout() {
	        
	        driver.findElement(By.id("username")).sendKeys("admin");
	        driver.findElement(By.id("password")).sendKeys("admin123");
	        driver.findElement(By.tagName("button")).click();

	       
	        driver.findElement(By.id("logoutBtn")).click();

	        // Verify redirect back to login page
	        String currentUrl = driver.getCurrentUrl();
	        Assert.assertTrue(currentUrl.contains("login.html"), "Logout failed! Not redirected to login page.");
	    }

}
