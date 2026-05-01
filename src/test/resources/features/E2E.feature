@e2e
Feature: 🔄 End-to-End Ecommerce Flow

  @e2e @smoke
  Scenario: Complete user journey – Login → Product → Cart → Checkout → Logout
    Given user is on login page
    When user logs in with valid credentials
    And user navigates to product
    And user adds product to cart
    And user completes payment
    Then order should be placed successfully
    And user logs out
    Then user should be logged out successfully
