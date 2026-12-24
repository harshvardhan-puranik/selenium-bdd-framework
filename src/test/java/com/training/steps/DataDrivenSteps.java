package com.training.steps;

import com.training.model.CartItem;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class DataDrivenSteps {

    @DataTableType
    public CartItem cartItemEntry(Map<String, String> row) {
        return new CartItem(row.get("item"), Integer.parseInt(row.get("quantity")));
    }

    @When("the shopper adds these items to the cart")
    public void addItemsToCart(List<CartItem> items) {
        for (CartItem cartItem : items) {
            System.out.println("Adding " + cartItem.getQuantity() + " x " + cartItem.getItem());
        }
        Assertions.assertFalse(items.isEmpty(), "Expected at least one cart item");
    }

    @Given("the API endpoint is reachable")
    public void apiEndpointReachable() {
        System.out.println("Running @api scenario with no browser opened");
    }

    @Then("the API responds with status {int}")
    public void apiRespondsWithStatus(int statusCode) {
        Assertions.assertEquals(200, statusCode);
    }
}
