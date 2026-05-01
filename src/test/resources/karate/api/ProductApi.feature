@api @product_api
Feature: 🛍️ API – Product List & Search

  Background:
    * url 'https://automationexercise.com/api'

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────
  @positive
  Scenario: GET all products list – should return 200 and product array
    Given path '/productsList'
    When method GET
    Then status 200
    And match response contains { responseCode: 200 }
    And def products = response.products
    And assert products.length > 0
    And match each products contains { id: '#number', name: '#string', price: '#string' }

  @positive
  Scenario: POST to search product with valid keyword "top" – should return results
    Given path '/searchProduct'
    And form field search_product = 'top'
    When method POST
    Then status 200
    And match response.responseCode == 200
    And assert response.products.length > 0
    And match each response.products contains { id: '#number', name: '#string' }

  @positive
  Scenario: POST to search product with keyword "jeans" – should return results
    Given path '/searchProduct'
    And form field search_product = 'jeans'
    When method POST
    Then status 200
    And match response.responseCode == 200
    And assert response.products.length > 0

  @positive
  Scenario: GET all brands list – should return 200 and brand array
    Given path '/brandsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And def brands = response.brands
    And assert brands.length > 0
    And match each brands contains { id: '#number', brand: '#string' }

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────
  @negative
  Scenario: POST to get all products – method not allowed
    Given path '/productsList'
    When method POST
    Then status 200
    And match response.responseCode == 405
    And match response.message == 'This request method is not supported.'

  @negative
  Scenario: PUT to all brands list – method not allowed
    Given path '/brandsList'
    When method PUT
    Then status 200
    And match response.responseCode == 405
    And match response.message == 'This request method is not supported.'

  @negative
  Scenario: POST search with empty keyword – should return all or handle gracefully
    Given path '/searchProduct'
    And form field search_product = ''
    When method POST
    Then status 200
    And match response.message != null
    And match response.message == 'Bad request, search_product parameter is missing in POST request.'

  @negative
  Scenario: POST search without search_product parameter
    Given path '/searchProduct'
    When method POST
    Then status 200
    And match response.responseCode == 400
    And match response.message contains 'missing'
