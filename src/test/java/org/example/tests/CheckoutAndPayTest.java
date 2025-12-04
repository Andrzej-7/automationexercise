package org.example.tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.example.core.Env;
import org.example.models.PaymentCard;
import org.example.models.TestUser;
import org.example.pages.*;
import org.example.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutAndPayTest extends BaseTest {

    private TestUser user;
    private PaymentCard card;

    private HomePage home;
    private LoginPage login;
    private CategoryPage category;
    private ProductsPage products;
    private CartPage cart;
    private CheckoutPage checkout;
    private PaymentPage payment;
    private SuccessPage success;

    @BeforeMethod
    public void setUpTest() {

        user = new TestUser(
                Env.get("TEST_USER_EMAIL"),
                Env.get("TEST_USER_PASSWORD")
        );

        card = new PaymentCard(
                Env.get("CARD_NAME"),
                Env.get("CARD_NUMBER"),
                Env.get("CARD_CVC"),
                Env.get("CARD_MONTH"),
                Env.get("CARD_YEAR")
        );

        home = new HomePage(page);
        login = new LoginPage(page);
        category = new CategoryPage(page);
        products = new ProductsPage(page);
        cart = new CartPage(page);
        checkout = new CheckoutPage(page);
        payment = new PaymentPage(page);
        success = new SuccessPage(page);

        home.goToSignupLogin();
        login.login(user.getEmail(), user.getPassword());

        Locator women = page.locator("a[href='#Women']").first();
        women.scrollIntoViewIfNeeded();
        women.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        women.click(new Locator.ClickOptions().setForce(true));

        Locator dress = page.locator("#Women a[href='/category_products/1']").first();
        dress.scrollIntoViewIfNeeded();
        dress.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        dress.click(new Locator.ClickOptions().setForce(true));
    }

    @Test
    public void checkoutAndPay() {
        Log.info("=== Starting Checkout & Payment Test ===");

        Log.step("Selecting first product");
        products.selectProductByIndex(0);

        Log.step("Adding to cart");
        products.addToCartFromDetails();
        products.clickViewCartFromModal();

        Log.step("Validating cart is not empty");
        Assert.assertTrue(cart.isProductInCart(), "Cart should not be empty");

        Log.step("Proceeding to checkout");
        cart.proceedToCheckout();
        checkout.clickPlaceOrder();

        Log.step("Submitting payment");
        payment.fillCard(card);

        Log.step("Checking success message");
        Assert.assertTrue(success.isSuccess(), "Payment not completed");

        Log.pass("Checkout test completed successfully!");
    }
}
