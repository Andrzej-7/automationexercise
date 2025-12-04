package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class AccountCreatedPage extends BasePage {

    private final String successMsg = "text=Account Created";
    private final String continueBtn = "a[data-qa='continue-button']";

    public AccountCreatedPage(Page page) {
        super(page);
    }


    public boolean isAccountCreated() {
        waitForVisible(successMsg);
        return page.locator(successMsg).isVisible();
    }


}
