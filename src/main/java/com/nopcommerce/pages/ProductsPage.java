package com.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends BasePage{

    private By productsHeader = By.cssSelector("img[alt='Your store name']");
    private By searchField = By.cssSelector("#small-searchterms");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By searchResultHeader = By.cssSelector("label[for='q']");
    private By productItems = By.cssSelector(".product-item");
    private By productPrice = By.cssSelector(".price.actual-price");
    private By addProductToCartButton = By.cssSelector(".product-box-add-to-cart-button");
    private By numberDisplayed = By.cssSelector(".cart-qty");
    private By cartLabel = By.cssSelector("#topcartlink");
    private By closeButton = By.cssSelector("span[title='Close']");


    public boolean isProductHeaderDisplayed() {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsHeader)).isDisplayed();
        return find(productsHeader).isDisplayed();
    }

    public void setSearchField(String searchText) {
        set(searchField, searchText);
    }

    public void clickSearchButton() {
        click(searchButton);
    }

    public String isSearchResultHeaderDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchResultHeader));
        return find(searchResultHeader).getText();
    }

    public List<WebElement> getAllProducts() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productItems));
        return driver.findElements(productItems);
    }

    public double getProductPrice(WebElement product) {
        WebElement priceElement = product.findElement(productPrice);
        String priceText = priceElement.getText().replace("$", "").replace(",", "").trim();
        return Double.parseDouble(priceText);
    }

    public void addToCart(WebElement product) {
        WebElement addToCartButton = product.findElement(addProductToCartButton);
        addToCartButton.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(numberDisplayed, getCartTotal() + 1 + ""));
    }

    public int getCartTotal() {
        String totalText = find(numberDisplayed).getText().replaceAll("[^\\d]", "");
        return Integer.parseInt(totalText);
    }

    public CartPage clickCartLabel() {
        click(closeButton);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        wait.until(ExpectedConditions.elementToBeClickable(cartLabel));

        click(cartLabel);
        return new CartPage();
    }

}
