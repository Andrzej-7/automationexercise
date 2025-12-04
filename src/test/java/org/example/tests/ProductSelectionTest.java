package org.example.tests;

import com.microsoft.playwright.Locator;
import org.example.models.Product;
import org.example.pages.CategoryPage;
import org.example.pages.ProductsPage;
import org.example.utils.Log;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Comparator;
import java.util.List;

public class ProductSelectionTest extends BaseTest {

    private CategoryPage category;
    private ProductsPage products;

    @BeforeMethod
    public void setUpTest() {
        category = new CategoryPage(page);
        products = new ProductsPage(page);
    }

    @Test
    public void selectSecondMatchingProduct() {
        Log.info("=== Starting Product Selection Test ===");

        Log.step("Opening Women → Dress category");
        category.goToWomenDresses();

        Log.step("Extracting product list");
        List<Locator> items = products.getAllProducts();

        Log.step("Converting UI → Product objects");
        List<Product> productList = items.stream()
                .map(item -> new Product(
                        item.locator(".productinfo p").innerText(),
                        Integer.parseInt(item.locator(".productinfo h2").innerText().replaceAll("[^0-9]", ""))
                ))
                .toList();

        Log.step("Sorting products by price and selecting 2nd");
        Product second = productList.stream()
                .sorted(Comparator.comparing(Product::getPrice))
                .toList()
                .get(1);

        int index = productList.indexOf(second);

        Log.step("Opening product: " + second.getName());
        products.selectProductByIndex(index);

        Log.step("Adding product to cart");
        products.addToCartFromDetails();

        Log.pass("Product selection test passed");
    }

}
