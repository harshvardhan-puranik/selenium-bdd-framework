package com.training.steps;

import com.training.model.Shopper;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {
    private WebDriver driver;

    @ParameterType("standard|locked out|problem")
    public Shopper shopper(String type) {
        return Shopper.valueOf(type.trim().replace(" ", "_").toUpperCase());
    }

    @Given("the shopper is on the login page")
    public void theShopperIsOnTheLoginPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");
    }

    @When("the {shopper} shopper signs in")
    public void theShopperSignsIn(Shopper shopper) {
        driver.findElement(By.id("user-name")).sendKeys(shopper.getUsername());
        driver.findElement(By.id("password")).sendKeys(shopper.getPassword());
        driver.findElement(By.id("login-button")).click();
    }

    @When("the shopper logs in as {string} with password {string}")
    public void login(String user, String password) {
        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @When("the shopper waits {int} seconds")
    public void waitsSeconds(int seconds) {
        // Placeholder for Exercise 2 {int} Cucumber expression check
    }

    @Then("the shopper lands on the products page")
    public void theShopperLandsOnTheProductsPage() {
        try {
            Assertions.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
        } finally {
            driver.quit();
        }
    }
}
