package base;

import com.microsoft.playwright.*;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Files;
import java.nio.file.Path;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setUp() {
        String selectedBrowser = System.getProperty("browser", "chromium");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);

        switch (selectedBrowser.toLowerCase()) {
            case "firefox": browser = playwright.firefox().launch(options); break;
            case "webkit": browser = playwright.webkit().launch(options); break;
            default: browser = playwright.chromium().launch(options);
        }

        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(10000);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && page != null) {
            try {
                Path folder = Path.of("test-output", "screenshots");
                Files.createDirectories(folder);
                page.screenshot(new Page.ScreenshotOptions()
                    .setPath(folder.resolve(result.getMethod().getMethodName() + ".png"))
                    .setFullPage(true));
                System.out.println("Failure screenshot: " + folder);
            } catch (Exception e) {
                System.out.println("Screenshot could not be saved: " + e.getMessage());
            }
        }
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
