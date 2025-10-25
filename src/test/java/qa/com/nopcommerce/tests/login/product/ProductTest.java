package qa.com.nopcommerce.tests.login.product;

import com.nopcommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa.com.nopcommerce.base.BaseTest;


public class ProductTest extends BaseTest {

    @Test
    public void testProductsHeaderIsDisplayed() {
        ProductsPage productsPage = loginPage.
                loginIntoApplication("mayome", "123abc");
        Assert.assertTrue(productsPage.isProductHeaderDisplayed(),
                "\n Products header is not displayed \n");
    }

    @Test
    public void testProductsSearch() {
        ProductsPage productsPage = loginPage.
                loginIntoApplication("mayome", "123abc");
        productsPage.setSearchField("Awesome");
        productsPage.clickSearchButton();
        String actualText = productsPage.isSearchResultHeaderDisplayed();
        Assert.assertTrue(actualText.contains("Search keyword:"),
                "\n Search result is not displayed \n");
    }

}



