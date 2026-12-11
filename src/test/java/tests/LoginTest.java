package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void validUserCanLogin() {
        LoginPage login = new LoginPage(page);
        login.open();
        login.login("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(page);
        Assert.assertEquals(inventory.getTitle(), "Products");
        Assert.assertTrue(page.url().contains("inventory.html"));
    }

    @Test
    public void lockedOutUserSeesError() {
        LoginPage login = new LoginPage(page);
        login.open();
        login.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(login.getErrorMessage().contains("locked out"));
    }
}
