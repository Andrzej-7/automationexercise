package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.core.BasePage;

public class CategoryPage extends BasePage {

    private final String womenToggle = "a[href='#Women']";
    private final String womenDress = "a[href='/category_products/1']";

    public CategoryPage(Page page) {
        super(page);
    }

    public void goToWomenDresses() {
        click(womenToggle);
        click(womenDress);
    }
}
