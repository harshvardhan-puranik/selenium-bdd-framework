Feature: Login and Cart

  Scenario Outline: Login outcomes
    Given the shopper is on the login page
    When the shopper logs in as "<username>" with password "<password>"
    Then the outcome is "<expected>"

    Examples:
      | username        | password     | expected                                                                  |
      | standard_user   | secret_sauce | products page                                                             |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |

  Scenario: Add multiple items to cart
    When the shopper adds these items to the cart
      | item                  | quantity |
      | Sauce Labs Backpack   | 1        |
      | Sauce Labs Bike Light | 2        |

  @api
  Scenario: API health check without browser
    Given the API endpoint is reachable
    Then the API responds with status 200
