package com.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage{

    private By usernameFIeld = By.xpath("(//input[@id='Username'])[1]");
    private By passwordField = By.xpath("(//input[@id='Password'])[1]");
    private By loginButton = By.xpath("(//button[normalize-space()='Log in'])[1]");
    private By errorMessage = By.cssSelector(".message-error.validation-summary-errors");


    public void setUsername(String username) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameFIeld));
        set(usernameFIeld, username);
    }

    public void setPassword(String password) {
        set(passwordField, password);
    }

    public ProductsPage clickLoginButton() {
        click(loginButton);
        return new ProductsPage();
    }

    public ProductsPage loginIntoApplication(String username, String password) {
        setUsername(username);
        setPassword(password);
        return clickLoginButton();
    }

    public String getErrorMessage() {
        return find(errorMessage).getText();
    }
}