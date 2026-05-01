@checkout
Feature: 💳 Checkout Flow – Address, Payment & Order Placement

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive @smoke
  Scenario: Complete checkout flow – Product to Order
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to product
    And user adds product to cart
    And user proceeds to checkout
    Then address confirmation should be displayed
    And user places order with valid payment details
    Then order should be placed successfully

  @positive
  Scenario: Address confirmation is displayed at checkout
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to product
    And user adds product to cart
    And user proceeds to checkout
    Then address confirmation should be displayed

  @positive @smoke
  Scenario: Payment details submitted and order placed
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to product
    And user adds product to cart
    And user completes payment
    Then order should be placed successfully

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: Checkout without login – should prompt login or registration
    Given user is on home page without login
    When user navigates to product
    And user adds product to cart
    And user proceeds to checkout
    Then login prompt should be displayed at checkout

  @negative
  Scenario: Payment with empty fields – validation should fire
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to product
    And user adds product to cart
    And user proceeds to checkout
    And user clicks Place Order
    And user submits payment without filling any fields
    Then payment validation error should be triggered

  @negative
  Scenario: Payment with invalid card details – dummy data
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to product
    And user adds product to cart
    And user proceeds to checkout
    And user clicks Place Order
    And user fills payment with invalid card "0000000000000000" cvc "000" month "13" year "1900"
    Then order placed confirmation or error should be handled

  @negative
  Scenario: Empty cart checkout attempt
    Given user is on login page
    And user logs in with valid credentials
    When user navigates to cart directly with empty cart
    And user proceeds to checkout
    Then empty cart message or checkout should be blocked
