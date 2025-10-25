package com.nopcommerce.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private By agreementCheckbox = By.cssSelector("#termsofservice");
    private By checkoutButton = By.cssSelector("#checkout");



    public void clickCheckBox() {
        click(agreementCheckbox);
    }

    public CheckoutPage clickCheckoutButton() {
        click(checkoutButton);
        return new CheckoutPage();
    }

//    public boolean isCartHeaderDisplayed() {
//        return find(cartHeader).isDisplayed();
//    }
//
//    // Method to get the list of products in the cart
//    public int getProductCount() {
//        return findAll(productList).size();
//    }
//
//    // Method to get the total price of items in the cart
//    public String getTotalPrice() {
//        return find(totalPrice).getText();
//    }
//
//    // Method to proceed to checkout
//    public CheckoutPage proceedToCheckout() {
//        click(checkoutButton);
//        return new CheckoutPage();
//    }
}
