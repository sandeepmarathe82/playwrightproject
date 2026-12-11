package pages;

import com.microsoft.playwright.Page;

public class InventoryPage {
    private final Page page;
    private final String title = "[data-test='title']";
    private final String products = "[data-test='inventory-item']";
    private final String addToCart = "[data-test^='add-to-cart']";
    private final String cartBadge = "[data-test='shopping-cart-badge']";

    public InventoryPage(Page page) {
        this.page = page;
    }

    public String getTitle() {
        return page.locator(title).innerText();
    }

    public int getProductCount() {
        return page.locator(products).count();
    }

    public void addFirstProductToCart() {
        page.locator(addToCart).first().click();
    }

    public String getCartCount() {
        return page.locator(cartBadge).innerText();
    }
}
