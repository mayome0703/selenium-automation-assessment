package qa.com.nopcommerce.tests.login.product;

import com.nopcommerce.pages.CartPage;
import com.nopcommerce.pages.CheckoutPage;
import com.nopcommerce.pages.ProductsPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa.com.nopcommerce.base.BaseTest;

import java.util.List;

public class CheckoutTest extends BaseTest {

    @Test
    public void testAddToCart() {
        ProductsPage productsPage = loginPage
                .loginIntoApplication("mayome", "123abc");
        productsPage.setSearchField("Awesome");
        productsPage.clickSearchButton();
        List<WebElement> products = productsPage.getAllProducts();

        boolean found = false;
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {
                double price1 = productsPage.getProductPrice(products.get(i));
                double price2 = productsPage.getProductPrice(products.get(j));
                if (price1 + price2 >= 200) {
                    productsPage.addToCart(products.get(i));
                    productsPage.addToCart(products.get(j));
                    found = true;
                    break;
                }
            }
            if (found) break;
        }
        CartPage cartPage = productsPage.clickCartLabel();
        cartPage.clickCheckBox();
        CheckoutPage checkoutPage = cartPage.clickCheckoutButton();
        checkoutPage.fillBillingInformation("Tahsina", "Rahman", "tahsina.mayome0703@gmail.com", "19", "70", "Dhaka", "1234", "1217", "1217", "01712345678");
        checkoutPage.clickContinueButton1();
        checkoutPage.clickContinueButton2();
        checkoutPage.clickContinueButton3();
        checkoutPage.clickContinueButton4();
        checkoutPage.clickContinueButton5();
        checkoutPage.fillCardInformation("Tahsina Rahman", "4111111111111111", "12", "2030", "129");
    }
}
