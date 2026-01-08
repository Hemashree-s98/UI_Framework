package org.example.utils;

import com.microsoft.playwright.Page;
import org.springframework.stereotype.Component;
import com.microsoft.playwright.options.LoadState;

@Component
public class TestUtils {

    public void waitForPageLoad(Page page, int timeoutMs) {
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    public void switchToFrame(Page page, String frameSelector) {
        page.frameLocator(frameSelector);
    }

    public String getPageTitle(Page page) {
        return page.title();
    }

    public String getPageUrl(Page page) {
        return page.url();
    }
}

