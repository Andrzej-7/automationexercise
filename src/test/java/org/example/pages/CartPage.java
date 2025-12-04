package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class CartPage extends BasePage {

    private final String cartRows = "#cart_info_table tbody tr";
    private final String checkoutBtn = "a.check_out";

    public CartPage(Page page) {
        super(page);
    }

    public boolean isProductInCart() {
        page.locator(cartRows).first().waitFor();
        return page.locator(cartRows).count() > 0;
    }

    public void proceedToCheckout() {
        click(checkoutBtn);
    }
}
