package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class LoginPage extends BasePage {

    private final String emailField = "input[data-qa='login-email']";
    private final String passwordField = "input[data-qa='login-password']";
    private final String loginBtn = "button[data-qa='login-button']";

    public LoginPage(Page page) {
        super(page);
    }

    public void login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginBtn);
    }
}
