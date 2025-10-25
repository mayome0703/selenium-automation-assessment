package qa.com.nopcommerce.tests.login;

import com.nopcommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import qa.com.nopcommerce.base.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginErrorMessage() {
        loginPage.setUsername("mayo");
        loginPage.setPassword("123abc");
        loginPage.clickLoginButton();
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains("Login was unsuccessful."));
    }

    @Test
    public void testSuccessfulLogin() {
        ProductsPage productsPage = loginPage.
                loginIntoApplication("mayome", "123abc");
        Assert.assertTrue(productsPage.isProductHeaderDisplayed(),
                "\n Products header is not displayed \n");
    }
}
