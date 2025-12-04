package org.example.tests;

import org.example.models.Account;
import org.example.pages.*;
import org.example.utils.AccountFactory;
import org.example.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    private Account account;

    private HomePage home;
    private SignUpPage signup;
    private AccountCreatedPage created;

    @BeforeMethod
    public void setUpTest() {
        account = AccountFactory.generate();

        home = new HomePage(page);
        signup = new SignUpPage(page);
        created = new AccountCreatedPage(page);
    }

    @Test
    public void userRegistrationFlow() {
        Log.info("=== Starting Registration Test ===");

        Log.step("Navigating to Signup/Login");
        home.goToSignupLogin();

        Log.step("Submitting first signup form for: " + account.getEmail());
        signup.fillFirstForm(account.getName(), account.getEmail());

        Log.step("Filling full account details");
        signup.fillAccountInformation(account);

        Log.step("Validating account creation");
        Assert.assertTrue(created.isAccountCreated(), "Account should be created");

        Log.pass("Registration successful for: " + account.getEmail());
    }

}
