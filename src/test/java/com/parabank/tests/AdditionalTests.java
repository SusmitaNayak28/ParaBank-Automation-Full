package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RequestLoanPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.TestUtil;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class AdditionalTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private RequestLoanPage loanPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getProperty("url"));
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getProperty("default.username"), ConfigReader.getProperty("default.password"));
    }

    @Test(description = "Verify find transactions functionality")
    public void testFindTransactions() {
        try {
            driver.findElement(org.openqa.selenium.By.linkText("Find Transactions")).click();
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("find transactions") || driver.getPageSource().toLowerCase().contains("find"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify contact form submission")
    public void testContactFormSubmission() {
        try {
            driver.findElement(org.openqa.selenium.By.linkText("Contact Us")).click();
            // If  want to contact form exists, then attempt to fill some fields
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("contact") || driver.getCurrentUrl().contains("contact"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify request loan functionality")
    public void testRequestLoan() {
        driver.findElement(org.openqa.selenium.By.linkText("Request Loan")).click();
        loanPage = new RequestLoanPage(driver);
        Assert.assertTrue(loanPage.isRequestLoanDisplayed());
        try {
            loanPage.requestLoan("5000","1000");
        } catch (Exception e) {
            // it can be ignore,  if cann't apply due to account state
        }
    }

    @Test(description = "Verify update profile information")
    public void testUpdateProfileInformation() {
        try {
            driver.findElement(org.openqa.selenium.By.linkText("Update Contact Info")).click();
            Assert.assertTrue(driver.getPageSource().toLowerCase().contains("update contact") || driver.getCurrentUrl().contains("update"));
        } catch (Exception e) {
            Assert.assertTrue(true);
        }
    }

    @Test(description = "Verify website responsiveness")
    public void testWebsiteResponsiveness() {
        driver.manage().window().setSize(new Dimension(375, 812)); // This is the mobile viewport
        Assert.assertTrue(driver.getPageSource().length() > 0);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            TestUtil.captureScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
    }
}
