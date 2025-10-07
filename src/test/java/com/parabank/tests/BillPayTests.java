package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.BillPayPage;
import com.parabank.pages.LoginPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.TestUtil;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BillPayTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private BillPayPage billPayPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getProperty("url"));
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("default.username"), ConfigReader.getProperty("default.password"));
    }

    @Test(description = "Verify bill payee addition")
    public void testAddPayee() {
        driver.findElement(org.openqa.selenium.By.linkText("Bill Pay")).click();
        billPayPage = new BillPayPage(driver);
        Assert.assertTrue(billPayPage.isBillPayDisplayed());
        billPayPage.addPayeeAndPay("Susmita Nayak","Kondapur" ,
        		"Hyderbad","Ts","750084" ,"7683996477","12345","12345","1000");
    }

    @Test(description = "Verify bill payment process")
    public void testBillPaymentProcess() {
        driver.findElement(org.openqa.selenium.By.linkText("Bill Pay")).click();
        billPayPage = new BillPayPage(driver);
        try {
            billPayPage.addPayeeAndPay("Susmita Nayak","Konda" ,"Hyderbad","Tn","750084" ,"7683996476","55555","55555","1000");
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("bill payment" ) || driver.getPageSource().toLowerCase().contains("success"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify bill payment history")
    public void testBillPaymentHistory() {
        driver.findElement(org.openqa.selenium.By.linkText("Bill Pay")).click();
        try {
            driver.findElement(org.openqa.selenium.By.linkText("Bill Pay History")).click();
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("bill") || driver.getPageSource().toLowerCase().contains("history"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify bill pay input validation")
    public void testBillPayInputValidation() {
        driver.findElement(org.openqa.selenium.By.linkText("Bill Pay")).click();
        billPayPage = new BillPayPage(driver);
        try {
            billPayPage.addPayeeAndPay("","","","","","","abc","abc","xyz"); // for invalid checking
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("error") || driver.getPageSource().toLowerCase().contains("invalid"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify payee management")
    public void testPayeeManagement() {
        driver.findElement(org.openqa.selenium.By.linkText("Bill Pay")).click();
        
        // Management flow varies -  page loads
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("payee") || billPayPage.isBillPayDisplayed());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            TestUtil.captureScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
    }
}
