package org.example.core;

import com.microsoft.playwright.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public BasePage() {
    }

    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    protected void click(String locator) {
        log.info("Clicking on element: {}", locator);
        page.locator(locator).click();
    }

    protected void type(String locator, String text) {
        log.info("Typing '{}' into: {}", text, locator);
        page.locator(locator).fill(text);
    }

    protected void waitForVisible(String locator) {
        log.info("Waiting for element to be visible: {}", locator);
        page.locator(locator).waitFor();
    }

}
