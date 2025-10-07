package com.parabank.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "input[value='Log In']")
    private WebElement loginButton;

    @FindBy(className = "error")
    private WebElement errorMessage;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Forgot login info?")
    private WebElement forgotLoginLink;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public AccountsOverviewPage login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return new AccountsOverviewPage(driver);
    }

    public String getErrorMessage() {
        try {
            waitForElementVisible(errorMessage);
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public RegisterPage clickRegister() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    public void clickForgotLoginInfo() {
        click(forgotLoginLink);
    }
}
