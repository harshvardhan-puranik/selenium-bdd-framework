Feature: Login

  Scenario: Valid shopper logs in
    Given the shopper is on the login page
    When the standard shopper signs in
    Then the shopper lands on the products page
