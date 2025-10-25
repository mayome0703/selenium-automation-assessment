package com.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage extends BasePage{


    private By firstNameField = By.cssSelector("#BillingNewAddress_FirstName");
    private By lastNameField = By.cssSelector("#BillingNewAddress_LastName");
    private By emailField = By.cssSelector("#BillingNewAddress_Email");
    private By countryDropdown = By.cssSelector("#BillingNewAddress_CountryId");
    private By stateDropdown = By.cssSelector("#BillingNewAddress_StateProvinceId");
    private By countyField = By.cssSelector("#BillingNewAddress_County");
    private By cityField = By.cssSelector("#BillingNewAddress_City");
    private By addressField = By.cssSelector("#BillingNewAddress_Address1");
    private By postalCodeField = By.cssSelector("#BillingNewAddress_ZipPostalCode");
    private By phoneNumberField = By.cssSelector("#BillingNewAddress_PhoneNumber");
    private By continueButton1 = By.xpath("//button[@onclick='Billing.save()']");
    private By continueButton2 = By.xpath("//button[@onclick='Shipping.save()']");
    private By continueButton3 = By.xpath("//button[@class='button-1 shipping-method-next-step-button']");
    private By continueButton4 = By.xpath("//button[@class='button-1 payment-method-next-step-button']");
    private By continueButton5 = By.xpath("//button[@class='button-1 payment-info-next-step-button']");
    private By cardholderNameField = By.cssSelector("#CardholderName");
    private By cardNumberField = By.cssSelector("#CardNumber");
    private By expirationMonthDropdown = By.cssSelector("#ExpireMonth");
    private By expirationYearDropdown = By.cssSelector("#ExpireYear");
    private By cardCodeField = By.cssSelector("#CardCode");

    private void selectFromDropdownByValue(By locator, String value) {
        Select dropdown = new Select(find(locator));
        dropdown.selectByValue(value);
    }

    public void setFirstNameField(String firstName) {
        set(firstNameField, firstName);
    }
    public void setLastNameField(String lastName) {
        set(lastNameField, lastName);
    }
    public void setEmailField(String email) {
        set(emailField, email);
    }
    public void setCountryByValue(String value) {
        selectFromDropdownByValue(countryDropdown, value);
    }

    public void setStateByValue(String value) {
        selectFromDropdownByValue(stateDropdown, value);
    }
    public void setCounty(String county) {
        set(countyField, county);
    }
    public void setCity(String city) {
        set(cityField, city);
    }
    public void setAddress(String address) {
        set(addressField, address);
    }
    public void setPostalCodeField(String postalCode) {
        set(postalCodeField, postalCode);
    }
    public void setPhoneNumber(String phoneNumber) {
        set(phoneNumberField, phoneNumber);
    }
    public void clickContinueButton1() {
        click(continueButton1);
    }
    public void clickContinueButton2() {
        click(continueButton2);
    }

    public void clickContinueButton3() {
        click(continueButton3);
    }
    public void clickContinueButton4() {
        click(continueButton4);
    }
    public void clickContinueButton5() {
        click(continueButton5);
    }

    public void fillBillingInformation(String firstName, String lastName, String email, String country,
                                       String state, String county, String city, String address,
                                       String postalCode, String phoneNumber) {
        setFirstNameField(firstName);
        setLastNameField(lastName);
        setEmailField(email);
        setCountryByValue(country);
        setStateByValue(state);
        setCounty(county);
        setCity(city);
        setAddress(address);
        setPostalCodeField(postalCode);
        setPhoneNumber(phoneNumber);
    }
    public void fillCardInformation(String cardholderName, String cardNumber, String expirationMonth,
                                    String expirationYear, String cardCode) {
        set(cardholderNameField, cardholderName);
        set(cardNumberField, cardNumber);
        selectFromDropdownByValue(expirationMonthDropdown, expirationMonth);
        selectFromDropdownByValue(expirationYearDropdown, expirationYear);
        set(cardCodeField, cardCode);
    }
}
