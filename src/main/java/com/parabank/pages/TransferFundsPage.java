package com.parabank.pages;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage extends BasePage {

    @FindBy(id = "fromAccountId")
    private WebElement fromAccount;

    @FindBy(id = "toAccountId")
    private WebElement toAccount;

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(css = "input[value='Transfer']")
    private WebElement transferButton;

    @FindBy(xpath = "//h1[contains(text(),'Transfer Funds')]")
    private WebElement header;

    @FindBy(xpath = "//div[@ng-if='showTransactionSuccess'] | //div[contains(text(),'Transfer Complete!')]")
    private WebElement transferSuccessMessage;

    public TransferFundsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void transfer(String from, String to, String amt) {
        new Select(fromAccount).selectByVisibleText(from);
        new Select(toAccount).selectByVisibleText(to);
        type(amount, amt);
        click(transferButton);
    }

    public boolean isTransferPageDisplayed() {
        try {
            waitForElementVisible(header);
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTransferSuccessMessage() {
        try {
            waitForElementVisible(transferSuccessMessage);
            return transferSuccessMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
