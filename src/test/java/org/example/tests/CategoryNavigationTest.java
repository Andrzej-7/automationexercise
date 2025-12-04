package org.example.tests;

import org.example.pages.CategoryPage;
import org.example.utils.Log;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CategoryNavigationTest extends BaseTest {

    @Test
    public void navigateToWomenDress() {
        Log.info("=== Category Navigation Test ===");
        CategoryPage category = new CategoryPage(page);
        Log.step("Navigating to Women → Dress");
        category.goToWomenDresses();
        Log.step("Validating URL");
        Assert.assertTrue(
                page.url().contains("/category_products/1"),
                "Not redirected to Women Dress category"
        );

        Log.pass("Category navigation test passed");
    }
}
