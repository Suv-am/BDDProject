Feature: Menu page activity

Scenario Outline: Add lowest product to the cart
  Given User is on home page
  When User enters valid "<username>" and "<password>"
  And User clicks on login button
  Then User is navigated to inventory page
  When User finds lowest price item
  And User clicks on add to cart button
  Then Cart count increased

Examples:
  | username | password |
  | standard_user | secret_sauce |

