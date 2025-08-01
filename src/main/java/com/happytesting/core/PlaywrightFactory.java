package com.happytesting.core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
    private static final ThreadLocal<Browser> browserThread = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread = new ThreadLocal<>();
    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();

    public static void initBrowser(String browserType) {
        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(true);

        Browser browser = switch (browserType.toLowerCase()) {
            case "chromium" -> playwright.chromium().launch(options);
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            default -> throw new IllegalArgumentException("Invalid browser type");
        };

        browserThread.set(browser);
        pageThread.set(browser.newPage());
    }

    public static Page getPage() {
        return pageThread.get();
    }

    public static void close() {
        browserThread.get().close();
        playwrightThread.get().close();
        browserThread.remove();
        pageThread.remove();
        playwrightThread.remove();
    }
}
