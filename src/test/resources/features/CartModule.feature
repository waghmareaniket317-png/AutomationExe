@cart
Feature: 🛒 Cart Module – Add, Update, Remove & Price Validation

  Background:
    Given user is on login page
    And user logs in with valid credentials

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive @smoke
  Scenario: Product added to cart successfully
    Given user is on product details page for product 1
    When user sets quantity to 1 and clicks Add To Cart
    Then product should be present in cart

  @positive
  Scenario: Multiple products added to cart
    Given user is on product details page for product 1
    When user sets quantity to 1 and clicks Add To Cart
    And user adds another product from product page 2
    Then cart should contain 2 or more items

  @positive
  Scenario: Cart quantity updated correctly
    Given user is on product details page for product 1
    When user sets quantity to 3 and clicks Add To Cart
    Then cart should show quantity 3 for that product

  @positive
  Scenario: Cart total price calculated correctly
    Given user is on product details page for product 1
    When user sets quantity to 2 and clicks Add To Cart
    Then total price in cart should equal unit price multiplied by quantity

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: Remove product and check empty cart message
    Given user is on product details page for product 1
    When user sets quantity to 1 and clicks Add To Cart
    And user removes the product from cart
    Then empty cart message should be displayed

  @negative
  Scenario: Update quantity with value 0 – invalid input
    Given user is on product details page for product 1
    When user sets quantity to 0 and clicks Add To Cart
    Then quantity should not be less than 1 in cart

  @negative
  Scenario: Update quantity with negative number
    Given user is on product details page for product 1
    When user sets quantity to -1 and clicks Add To Cart
    Then quantity should not be less than 1 in cart
