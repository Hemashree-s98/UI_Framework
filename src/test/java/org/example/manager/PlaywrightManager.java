package org.example.manager;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PlaywrightManager {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @Value("${playwright.headless:false}")
    private boolean headless;

    @Value("${playwright.browser:chromium}")
    private String browserType;

    public Page initializeBrowser() {
        playwright = Playwright.create();

        if ("firefox".equalsIgnoreCase(browserType)) {
            browser = playwright.firefox().launch(
                new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(headless)
            );
        } else if ("webkit".equalsIgnoreCase(browserType)) {
            browser = playwright.webkit().launch(
                new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(headless)
            );
        } else {
            browser = playwright.chromium().launch(
                new com.microsoft.playwright.BrowserType.LaunchOptions().setHeadless(headless)
            );
        }

        context = browser.newContext();
        page = context.newPage();
        return page;
    }

    public Page getPage() {
        return page;
    }

    public void closeBrowser() {
        if (context != null) {
            context.close();
        }
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}

