package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class CheckoutPage extends BasePage {

    private final String placeOrderBtn = "a[href='/payment']";

    public CheckoutPage(Page page) {
        super(page);
    }

    public void clickPlaceOrder() {
        click(placeOrderBtn);
    }
}
