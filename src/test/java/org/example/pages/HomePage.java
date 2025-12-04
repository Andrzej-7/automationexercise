package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class HomePage extends BasePage {

    private final String signupLoginBtn = "a[href='/login']";

    public HomePage(Page page) {
        super(page);
    }

    public void goToSignupLogin() {
        click(signupLoginBtn);
    }
}
