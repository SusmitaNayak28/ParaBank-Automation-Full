package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BillPayPage extends BasePage {

    @FindBy(id = "payee.name")
    private WebElement payeeName;

    @FindBy(id = "payee.address.street")
    private WebElement payeeAddress;
    
    @FindBy(id = "payee.address.city")
    private WebElement payeeCity;
    
    @FindBy(id = "payee.address.state")
    private WebElement payeeState;
    
    @FindBy(id = "payee.address.zipCode")
    private WebElement payeeZipCode;
    
    @FindBy(id = "payee.phoneNumber")
    private WebElement payeePhoneNumber;

    @FindBy(id = "payee.accountNumber")
    private WebElement payeeAccount;

    @FindBy(id = "verifyAccount")
    private WebElement verifyAccount;

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(css = "input[value='Send Payment']")
    private WebElement sendPayment;

    @FindBy(xpath = "//h1[contains(text(),'Bill Pay')]")
    private WebElement header;

    public BillPayPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void addPayeeAndPay(String name, String addr, String city ,String state, String zipcode , String phone , String acc, String verifyAcc, String amt) {
        type(payeeName, name);
        type(payeeAddress, addr);
        type(payeeCity, city);
        type(payeeState, state);
        type(payeeZipCode, zipcode);        
        type(payeePhoneNumber, phone);
        type(payeeAccount, acc);
        type(verifyAccount, verifyAcc);
        type(amount, amt);
        click(sendPayment);
    }

    public boolean isBillPayDisplayed() {
        try {
            waitForElementVisible(header);
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
