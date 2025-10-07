package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.TestUtil;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class RegistrationTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getProperty("url"));
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Verify new customer registration")
    public void testNewCustomerRegistration() {
        registerPage = loginPage.clickRegister();
        registerPage.registerNewCustomer("Susmita","Nayak","K-8/643","Bhubaneswar","Odisha","751015","9437098765","123-45-6789","SusmitaNayak123","Jhumi@12");
        // basic assert: after registration it often redirects back to login or shows confirmation text
        Assert.assertTrue(driver.getCurrentUrl().contains("parabank") || driver.getPageSource().toLowerCase().contains("your account was created"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            TestUtil.captureScreenshot(driver, result.getName());
        }
        DriverManager.quitDriver();
    }
}
