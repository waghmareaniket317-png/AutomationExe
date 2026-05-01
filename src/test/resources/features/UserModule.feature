@user
Feature: 👤 User Module – Registration, Login & Logout

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive @smoke @registration
  Scenario: Valid user registration with all correct details
    Given user is on login page
    When user registers with name "NewUser_Auto", email "newuser_auto_001@test.com" and password "Test@123"
    Then account should be created successfully

  @positive @smoke @login
  Scenario: Login with valid email and password
    Given user is on login page
    When user logs in with valid credentials
    Then user should be logged in successfully

  @positive @smoke @logout
  Scenario: Logout successfully after login
    Given user is on login page
    When user logs in with valid credentials
    And user logs out
    Then user should be logged out successfully

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative @registration
  Scenario: Register with already existing email
    Given user is on login page
    When user registers with name "Test", email "testuser_aniket01@gmail.com" and password "Test@123"
    Then email already exists error should be displayed

  @negative @login
  Scenario: Login with wrong password
    Given user is on login page
    When user enters email "testuser_aniket01@gmail.com" and wrong password "WrongPass999"
    Then error message should be displayed

  @negative @login
  Scenario: Login with empty fields
    Given user is on login page
    When user clicks login without entering credentials
    Then validation message should be displayed

  @negative @login
  Scenario: Login with invalid email format
    Given user is on login page
    When user enters email "abc.com" and wrong password "Test@123"
    Then email format validation message should appear
