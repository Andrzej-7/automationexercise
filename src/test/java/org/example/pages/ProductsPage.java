package org.example.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.example.core.BasePage;

import java.util.List;

public class ProductsPage extends BasePage {

    private final String productCard = ".product-image-wrapper";
    private final String addToCartDetailsBtn = "button.btn.btn-default.cart";

    public ProductsPage(Page page) {
        super(page);
    }

    public List<Locator> getAllProducts() {
        return page.locator(productCard).all();
    }

    public void selectProductByIndex(int index) {
        List<Locator> products = getAllProducts();

        products.get(index)
                .locator("a[href*='product_details']")
                .click();

        page.locator("div.product-information").waitFor();
    }

    public void addToCartFromDetails() {
        page.locator(addToCartDetailsBtn)
                .click(new Locator.ClickOptions().setForce(true));

        page.locator("#cartModal").waitFor();
    }

    public void clickViewCartFromModal() {
        page.locator("#cartModal a:has-text('View Cart')").waitFor();
        page.locator("#cartModal a:has-text('View Cart')").click();
    }
}
