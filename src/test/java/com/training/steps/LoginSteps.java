package com.training.steps;

import com.training.context.TestContext;
import com.training.model.Shopper;
import com.training.pages.LoginPage;
import com.training.utils.DriverFactory;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    private final TestContext context;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @ParameterType("standard|locked out|problem")
    public Shopper shopper(String type) {
        return Shopper.valueOf(type.trim().replace(" ", "_").toUpperCase());
    }

    @Given("the shopper is on the login page")
    public void theShopperIsOnTheLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open();
    }

    @When("the {shopper} shopper signs in")
    public void theShopperSignsIn(Shopper shopper) {
        context.setProductsPage(loginPage.loginAs(shopper.getUsername(), shopper.getPassword()));
    }

    @When("the shopper logs in as {string} with password {string}")
    public void login(String user, String password) {
        context.setProductsPage(loginPage.loginAs(user, password));
    }

    @Then("the shopper lands on the products page")
    public void theShopperLandsOnTheProductsPage() {
        Assertions.assertTrue(context.getProductsPage().isLoaded(), "Products page did not load");
    }

    @Then("the outcome is {string}")
    public void theOutcomeIs(String expected) {
        if ("products page".equalsIgnoreCase(expected)) {
            Assertions.assertTrue(context.getProductsPage().isLoaded(), "Expected products page");
        } else {
            Assertions.assertEquals(expected, loginPage.getErrorMessage());
        }
    }
}
