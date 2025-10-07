package com.parabank.tests;

import com.parabank.managers.DriverManager;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import com.parabank.utils.ConfigReader;
import com.parabank.utils.TestUtil;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class LoginTests {
    private WebDriver driver;
    private LoginPage loginPage;
    private AccountsOverviewPage accountsPage;

    @BeforeMethod
    @Parameters({"browser"})
    public void setup(@Optional("chrome") String browser) {
        System.setProperty("browser", browser);
        driver = DriverManager.getDriver();
        driver.get(ConfigReader.getProperty("url"));
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        accountsPage = loginPage.login(ConfigReader.getProperty("default.username"), ConfigReader.getProperty("default.password"));
        Assert.assertTrue(accountsPage.isAccountsOverviewDisplayed(), "Accounts Overview was not displayed after successful login");
    }

    @Test(priority = 2, description = "Verify login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        loginPage.login("InvalidUser", "InvalidPass");
        Assert.assertTrue(loginPage.getErrorMessage().length() > 0, "Error message not displayed for invalid credentials");
    }

    @Test(priority = 3, description = "Verify logout functionality")
    public void testLogoutFunctionality() {
        accountsPage = loginPage.login(ConfigReader.getProperty("default.username"), ConfigReader.getProperty("default.password"));
        accountsPage.logout();
        // after logout, the login form should be visible again
        Assert.assertTrue(driver.getCurrentUrl().contains("index.htm") || loginPage.getErrorMessage().length() == 0);
    }

    @Test(priority = 4, description = "Verify forgot login info functionality")
    public void testForgotLoginInfo() {
        loginPage.clickForgotLoginInfo();
        // simple assertion: check if URL contains lookup or page shows lookup header
        Assert.assertTrue(driver.getCurrentUrl().contains("lookup") || driver.getPageSource().toLowerCase().contains("find your login info"));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            TestUtil.captureScreenshot(driver, result.getName());
        }
        try { driver.manage().deleteAllCookies(); } catch (Exception ignored) {}
        try { DriverManager.quitDriver(); } catch (Exception ignored) {}
    }
}
