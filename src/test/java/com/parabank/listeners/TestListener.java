package com.parabank.listeners;

import com.parabank.managers.DriverManager;
import com.parabank.utils.TestUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        TestUtil.captureScreenshot(driver, result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // custom report generation could be placed here
    }
}
