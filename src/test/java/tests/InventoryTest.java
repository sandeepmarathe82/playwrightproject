package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest {
    private InventoryPage inventory;

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage login = new LoginPage(page);
        login.open();
        login.login("standard_user", "secret_sauce");
        inventory = new InventoryPage(page);
    }

    @Test
    public void productsAreDisplayed() {
        Assert.assertEquals(inventory.getTitle(), "Products");
        Assert.assertTrue(inventory.getProductCount() > 0);
    }

    @Test
    public void userCanAddProductToCart() {
        inventory.addFirstProductToCart();
        Assert.assertEquals(inventory.getCartCount(), "1");
    }
}
