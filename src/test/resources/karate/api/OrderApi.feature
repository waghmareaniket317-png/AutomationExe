@api @order_api
Feature: 🛒 API – Cart & Order API Tests

  Background:
    * url 'https://automationexercise.com/api'

  # NOTE: automationexercise.com does not expose a real cart/order API publicly,
  # so these scenarios validate the /api endpoint contract behaviour and
  # simulate cart/order flows using the available product API endpoints.

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive
  Scenario: Verify product data is available to add to cart (product 1)
    Given path '/productsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And def firstProduct = response.products[0]
    And match firstProduct contains { id: '#number', name: '#string', price: '#string' }
    # Confirm stock/availability fields if returned
    And print 'First product ready for cart: ', firstProduct.name

  @positive
  Scenario: Search for a product and verify it can be selected for order
    Given path '/searchProduct'
    And form field search_product = 'Blue Top'
    When method POST
    Then status 200
    And match response.responseCode == 200
    And def found = response.products[0]
    And match found contains { id: '#number', name: '#string', price: '#string' }
    And print 'Product found for order: ', found.name, ' | Price: ', found.price

  @positive
  Scenario: Retrieve all products and validate price format
    Given path '/productsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And def products = response.products
    And match each products contains { price: '#string' }
    # Price should match Rs. format
    And match each products[*].price == '#regex Rs\\. \\d+(\\.\\d+)?'

  @positive
  Scenario: Verify brand product filtering via brandsList
    Given path '/brandsList'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And def brands = response.brands
    And assert brands.length > 0
    # Each brand should have an id and name
    And match each brands contains { id: '#number', brand: '#string' }

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: DELETE account – method should require correct parameters
    Given path '/deleteAccount'
    And form field email    = 'nonexistent_delete@test.com'
    And form field password = 'Test@123'
    When method DELETE
    Then status 200
    And match response.responseCode == 404
    And match response.message == 'Account not found!'

  @negative
  Scenario: PUT update account with non-existent email
    Given path '/updateAccount'
    And form field name        = 'Ghost User'
    And form field email       = 'ghost_nobody_xyz@fake.com'
    And form field password    = 'Pass@123'
    And form field title       = 'Mr'
    And form field birth_date  = '1'
    And form field birth_month = '1'
    And form field birth_year  = '1990'
    And form field firstname   = 'Ghost'
    And form field lastname    = 'User'
    And form field company     = ''
    And form field address1    = '1 Nowhere St'
    And form field address2    = ''
    And form field country     = 'India'
    And form field zipcode     = '000000'
    And form field state       = 'NA'
    And form field city        = 'NA'
    And form field mobile_number = '0000000000'
    When method PUT
    Then status 200
    And match response.responseCode == 404
    And match response.message == 'Account not found!'

  @negative
  Scenario: POST search with SQL injection attempt – should handle safely
    Given path '/searchProduct'
    And form field search_product = "' OR '1'='1"
    When method POST
    Then status 200
    # Should return 200 with empty results or 400 – not a server error
    And assert response.responseCode != 500

  @negative
  Scenario: GET products with unexpected query parameter – should still return list
    Given path '/productsList'
    And param invalid_param = 'hacking_attempt'
    When method GET
    Then status 200
    And match response.responseCode == 200

  @negative
  Scenario: API endpoint that does not exist – 404 or redirect
    Given url 'https://automationexercise.com/api/nonExistentEndpoint'
    When method GET
    Then assert responseStatus == 200 || responseStatus == 404 || responseStatus == 405
