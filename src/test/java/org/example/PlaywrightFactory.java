package org.example;

import com.microsoft.playwright.*;
import org.example.core.Config;

public class PlaywrightFactory {

    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThread = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThread = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread = new ThreadLocal<>();

    public static void init() {
        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);

        String browserName = Config.get("browser").toLowerCase();

        BrowserType browserType = switch (browserName) {
            case "firefox" -> playwright.firefox();
            case "chromium" -> playwright.chromium();
            default -> throw new RuntimeException("Unknown browser: " + browserName);
        };

        Browser browser = browserType.launch(
                new BrowserType.LaunchOptions().setHeadless(Boolean.parseBoolean(Config.get("headless")))
        );
        browserThread.set(browser);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setStorageStatePath(null)
        );
        contextThread.set(context);

        Page page = context.newPage();
        pageThread.set(page);
    }

    public static Page getPage() {
        return pageThread.get();
    }

    public static void cleanup() {
        try {
            if (contextThread.get() != null) contextThread.get().close();
            if (browserThread.get() != null) browserThread.get().close();
            if (playwrightThread.get() != null) playwrightThread.get().close();
        } finally {
            contextThread.remove();
            browserThread.remove();
            pageThread.remove();
            playwrightThread.remove();
        }
    }
}
