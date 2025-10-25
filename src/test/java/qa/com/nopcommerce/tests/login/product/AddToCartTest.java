package qa.com.nopcommerce.tests.login.product;

import com.nopcommerce.pages.ProductsPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa.com.nopcommerce.base.BaseTest;

import java.util.List;

public class AddToCartTest extends BaseTest {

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
        System.out.println("Cart total: " + productsPage.getCartTotal());
        Assert.assertTrue(productsPage.getCartTotal() == 2, "\n Total product is 2 \n");
    }
}
