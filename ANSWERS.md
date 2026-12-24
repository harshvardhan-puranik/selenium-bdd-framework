# ANSWERS

## 2
Regex: `@When("^the shopper logs in as \"([^\"]*)\" with password \"([^\"]*)\"$")`
Cucumber expression: `@When("the shopper logs in as {string} with password {string}")`
I prefer the Cucumber expression because it is easier to read, avoids regex escaping mistakes, and works cleanly with typed placeholders like `{int}` and custom parameter types.

## 4
Cucumber refuses to choose between two matching step definitions because silently picking one would cause nondeterministic test execution. I resolved it by keeping both step classes and ensuring only one owns the exact `the shopper is on the login page` wording.

## 5
`@Before` hooks execute in ascending order (`1`, then `2`) so configuration loads before the driver starts. `@After` hooks execute in descending order (`2`, then `1`) so the failure screenshot is captured before the driver quits.

## 12
A mutable `static` field is shared across the entire JVM, so parallel scenarios overwrite each other's `ProductsPage` and cart state and cause flaky, order-dependent failures. Injecting `TestContext` via PicoContainer isolates state per scenario.

## 14
Compared to the built-in HTML report, the third-party report (e.g., Extent/Allure) provides richer failure trend summaries, tag and feature breakdown charts, timeline views, and cleaner attachment grouping for the failing scenarios.

## 15
| Browser | Pass Rate | Wall-Clock Time | Notes |
| --- | --- | --- | --- |
| chrome | Pending Maven run | Pending Maven run | Run `mvn test -Dbrowser=chrome` to record |
| firefox | Pending Maven run | Pending Maven run | Run `mvn test -Dbrowser=firefox` to record |
| chrome-headless | Pending Maven run | Pending Maven run | Run `mvn test -Dbrowser=chrome-headless` to record |

## 16
### Raw AI Output (Unedited)
```gherkin
Feature: Sauce Demo Checkout
  Scenario: User buys a backpack
    Given I open Chrome and navigate to [https://www.saucedemo.com](https://www.saucedemo.com)
    When I type "standard_user" into the #user-name field
    And I type "secret_sauce" into the #password field
    And I click the #login-button button
    And I click the backpack button
    Then the database should record a completed order
    And the user receives a confirmation email

  Scenario: Standard user purchases a backpack
    Given I open Chrome and navigate to [https://www.saucedemo.com](https://www.saucedemo.com)
    When I type "standard_user" into the #user-name field
    And I type "secret_sauce" into the #password field
    And I click the #login-button button
    And I click the backpack button
    Then the checkout succeeds