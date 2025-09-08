package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.BaseTest;
import utilities.ExcelUtils;

import java.io.IOException;

public class PolicyTests extends BaseTest {
	
	@DataProvider(name="policyDataFromExcel")
    public Object[][] getPolicyDataFromExcel() throws IOException {
        // Excel file path 
        String filePath = System.getProperty("user.dir") + "/TestData.xlsx";
        return ExcelUtils.getSheetData(filePath, "PolicyData");
    }

    @Test(dataProvider="policyDataFromExcel")
    public void createPolicyTest(String type, String coverage, String age) {
        driver.get("file:///C:/Users/sourav/Desktop/Insurance%20portal/policy.html");

        // Fill form
        driver.findElement(By.id("policyType")).sendKeys(type);
        driver.findElement(By.id("coverage")).sendKeys(coverage);
        driver.findElement(By.id("age")).sendKeys(age);
        driver.findElement(By.xpath("//button[text()='Create Policy']")).click();

        // Validation
        String msg = driver.findElement(By.id("message")).getText();
        Assert.assertTrue(msg.contains("Policy Created"),
                "Policy creation failed for type: " + type);
    }

}
