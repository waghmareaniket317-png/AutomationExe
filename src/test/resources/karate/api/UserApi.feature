@api @user_api
Feature: 👤 API – User Registration, Login & Account Management

  Background:
    * url 'https://automationexercise.com/api'

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive
  Scenario: POST create user account with valid data
    Given path '/createAccount'
    And form field name        = 'APITestUser'
    And form field email       = 'apitest_unique_' + java.lang.System.currentTimeMillis() + '@test.com'
    And form field password    = 'Test@12345'
    And form field title       = 'Mr'
    And form field birth_date  = '1'
    And form field birth_month = '1'
    And form field birth_year  = '1990'
    And form field firstname   = 'API'
    And form field lastname    = 'Tester'
    And form field company     = 'TestCo'
    And form field address1    = '123 Test Street'
    And form field address2    = 'Suite 100'
    And form field country     = 'India'
    And form field zipcode     = '431001'
    And form field state       = 'Maharashtra'
    And form field city        = 'Aurangabad'
    And form field mobile_number = '9876543210'
    When method POST
    Then status 200
    And match response.responseCode == 201
    And match response.message == 'User created!'

  @positive
  Scenario: POST login with valid credentials
    Given path '/verifyLogin'
    And form field email    = 'testuser_aniket01@gmail.com'
    And form field password = 'Test@123'
    When method POST
    Then status 200
    And match response.responseCode == 200
    And match response.message == 'User exists!'

  @positive
  Scenario: GET user account detail by email
    Given path '/getUserDetailByEmail'
    And param email = 'testuser_aniket01@gmail.com'
    When method GET
    Then status 200
    And match response.responseCode == 200
    And def user = response.user
    And match user contains { id: '#number', email: '#string', name: '#string' }

  @positive
  Scenario: PUT update user account – change name
    Given path '/updateAccount'
    And form field name        = 'UpdatedName'
    And form field email       = 'testuser_aniket01@gmail.com'
    And form field password    = 'Test@123'
    And form field title       = 'Mr'
    And form field birth_date  = '1'
    And form field birth_month = '1'
    And form field birth_year  = '1990'
    And form field firstname   = 'Updated'
    And form field lastname    = 'User'
    And form field company     = 'TestCo'
    And form field address1    = '123 Updated Street'
    And form field address2    = ''
    And form field country     = 'India'
    And form field zipcode     = '431001'
    And form field state       = 'Maharashtra'
    And form field city        = 'Aurangabad'
    And form field mobile_number = '9876543210'
    When method PUT
    Then status 200
    And match response.responseCode == 200
    And match response.message == 'User updated!'

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: POST login with invalid email and password
    Given path '/verifyLogin'
    And form field email    = 'notexist@fake.com'
    And form field password = 'WrongPass123'
    When method POST
    Then status 200
    And match response.responseCode == 404
    And match response.message == 'User not found!'

  @negative
  Scenario: POST login with valid email but wrong password
    Given path '/verifyLogin'
    And form field email    = 'testuser_aniket01@gmail.com'
    And form field password = 'WrongPass999'
    When method POST
    Then status 200
    And match response.responseCode == 404
    And match response.message == 'User not found!'

  @negative
  Scenario: POST verifyLogin without email parameter
    Given path '/verifyLogin'
    And form field password = 'Test@123'
    When method POST
    Then status 200
    And match response.responseCode == 400
    And match response.message contains 'missing'

  @negative
  Scenario: GET verifyLogin – method not allowed
    Given path '/verifyLogin'
    When method GET
    Then status 200
    And match response.responseCode == 405
    And match response.message == 'This request method is not supported.'

  @negative
  Scenario: DELETE method on verifyLogin without auth – not supported
    Given path '/verifyLogin'
    When method DELETE
    Then status 200
    And match response.responseCode == 405

  @negative
  Scenario: POST create account with already registered email
    Given path '/createAccount'
    And form field name        = 'Existing User'
    And form field email       = 'testuser_aniket01@gmail.com'
    And form field password    = 'Test@123'
    And form field title       = 'Mr'
    And form field birth_date  = '1'
    And form field birth_month = '1'
    And form field birth_year  = '1990'
    And form field firstname   = 'Test'
    And form field lastname    = 'User'
    And form field company     = ''
    And form field address1    = '123 Street'
    And form field address2    = ''
    And form field country     = 'India'
    And form field zipcode     = '431001'
    And form field state       = 'MH'
    And form field city        = 'Aurangabad'
    And form field mobile_number = '9876543210'
    When method POST
    Then status 200
    And match response.responseCode == 400
    And match response.message == 'Email already exists!'

  @negative
  Scenario: GET user detail with non-existent email
    Given path '/getUserDetailByEmail'
    And param email = 'doesnotexist_xyz@fake.com'
    When method GET
    Then status 200
    And match response.responseCode == 404
    And match response.message == 'Account not found with this email, try another email!'
