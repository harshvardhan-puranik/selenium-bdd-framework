Feature: Checkout

  Scenario: Standard shopper adds items to cart
    Given the shopper is on the login page
    When the standard shopper signs in
    And the shopper adds these items to the cart
      | item                  | quantity |
      | Sauce Labs Backpack   | 1        |
      | Sauce Labs Bike Light | 2        |
    Then the shopper lands on the products page
