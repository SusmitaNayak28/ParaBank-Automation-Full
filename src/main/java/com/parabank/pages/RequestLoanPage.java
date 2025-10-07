package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RequestLoanPage extends BasePage {

    @FindBy(id = "amount")
    private WebElement amount;

    @FindBy(id = "downPayment")
    private WebElement downPayment;

    @FindBy(css = "input[value='Apply Now']")
    private WebElement applyNow;

    @FindBy(xpath = "//h1[contains(text(),'Request Loan')]")
    private WebElement header;

    public RequestLoanPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void requestLoan(String amt, String down) {
        type(amount, amt);
        type(downPayment, down);
        click(applyNow);
    }

    public boolean isRequestLoanDisplayed() {
        try {
            waitForElementVisible(header);
            return header.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
