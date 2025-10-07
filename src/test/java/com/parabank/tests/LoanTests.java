package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RequestLoanPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.TestUtil;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class LoanTests {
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
    }

    @Test(description = "Verify request loan page opens")
    public void testRequestLoan() {
        loginPage.login(ConfigReader.getProperty("default.username"), ConfigReader.getProperty("default.password"));
        driver.findElement(org.openqa.selenium.By.linkText("Request Loan")).click();
        loanPage = new RequestLoanPage(driver);
        Assert.assertTrue(loanPage.isRequestLoanDisplayed());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            TestUtil.captureScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
    }
}
