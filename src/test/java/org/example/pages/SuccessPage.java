package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class SuccessPage extends BasePage {

    private final String successText = "text=Order Placed!";

    public SuccessPage(Page page) {
        super(page);
    }

    public boolean isSuccess() {
        return page.waitForSelector(successText).isVisible();
    }
}
