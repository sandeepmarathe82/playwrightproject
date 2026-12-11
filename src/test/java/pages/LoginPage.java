package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;
    private final String username = "[data-test='username']";
    private final String password = "[data-test='password']";
    private final String loginButton = "[data-test='login-button']";
    private final String errorMessage = "[data-test='error']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate("https://www.saucedemo.com/");
    }

    public void login(String user, String pass) {
        page.locator(username).fill(user);
        page.locator(password).fill(pass);
        page.locator(loginButton).click();
    }

    public String getErrorMessage() {
        return page.locator(errorMessage).innerText();
    }
}
