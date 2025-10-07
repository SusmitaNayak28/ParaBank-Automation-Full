package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import java.util.List;

public class AccountsOverviewPage extends BasePage {

    @FindBy(xpath = "//h1[contains(text(),'Accounts Overview')]")
    private WebElement header;

    @FindBy(linkText = "Open New Account")
    private WebElement openNewAccountLink;

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isAccountsOverviewDisplayed() {
        try {
            waitForElementVisible(header);
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        driver.findElement(By.linkText("Log Out")).click();
    }

    public void goToAccountDetailsByIndex(int index) {
        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='accountTable']//tbody//tr"));
        if (rows.size() >= index+1) {
            rows.get(index).findElement(By.tagName("a")).click();
        }
    }

    public void openNewAccount() {
        click(openNewAccountLink);
    }
}
