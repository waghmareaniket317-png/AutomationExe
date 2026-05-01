@product
Feature: 🛍️ Product Module – Listing, Search, Details & Category Navigation

  Background:
    Given user is on login page
    And user logs in with valid credentials

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive @smoke
  Scenario: Product list loads properly
    When user navigates to products page
    Then product list should be displayed

  @positive @smoke
  Scenario: Search valid product – existing item
    When user navigates to products page
    And user searches for product "Tops"
    Then search results should be displayed with at least 1 product

  @positive @smoke
  Scenario: Product details page opens correctly
    When user navigates to products page
    And user opens first product details
    Then product detail information should be visible

  @positive
  Scenario: Category navigation – Women
    When user navigates to category "Women" > "Dress"
    Then products for selected category should be displayed

  @positive
  Scenario: Category navigation – Men
    When user navigates to category "Men" > "Jeans"
    Then products for selected category should be displayed

  @positive
  Scenario: Category navigation – Kids
    When user navigates to category "Kids"
    Then products for selected category should be displayed

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: Search invalid product – no results
    When user navigates to products page
    And user searches for product "xyznonexistentproduct123"
    Then no products should be found in search results

  @negative
  Scenario: Open broken product URL
    When user opens a non-existent product URL
    Then page should handle missing product gracefully
