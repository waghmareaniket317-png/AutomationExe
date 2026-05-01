@contact
Feature: 📩 Contact Form – Valid Submission, File Upload & Negative Cases

  Background:
    Given user is on login page

  # ─────────────────────────────────────────────────────────────────
  # ✅ POSITIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @positive @smoke
  Scenario: Valid name, email, subject and message submission
    When user navigates to contact us page
    And user fills contact form with name "John Doe", email "john@test.com", subject "Test Subject", message "This is a valid test message"
    And user submits the contact form
    Then success message should be displayed on contact form

  @positive
  Scenario: File upload in contact form succeeds
    When user navigates to contact us page
    And user fills contact form with name "Jane Doe", email "jane@test.com", subject "File Test", message "Attaching a file"
    And user uploads a file to the contact form
    And user submits the contact form
    Then success message should be displayed on contact form

  # ─────────────────────────────────────────────────────────────────
  # ❌ NEGATIVE TEST CASES
  # ─────────────────────────────────────────────────────────────────

  @negative
  Scenario: Empty form submission – all fields blank
    When user navigates to contact us page
    And user submits the contact form without filling any field
    Then name field validation message should appear

  @negative
  Scenario: Invalid email format in contact form
    When user navigates to contact us page
    And user fills contact form with name "Test User", email "invalidemail.com", subject "Test", message "Hello"
    And user submits the contact form
    Then email validation message should appear on contact form

  @negative
  Scenario: Large message with special characters
    When user navigates to contact us page
    And user fills contact form with name "Test@User#!", email "test@test.com", subject "Special !@#$%^&*()", message "This is a very long message with special characters: !@#$%^&*()_+-=[]{}|;':\",./<>? and unicode: ñçü 你好 こんにちは 안녕하세요 and emojis 🎉🚀✅❌ repeated many times. This is a very long message with special characters: !@#$%^&*()_+-=[]{}|;':\",./<>? repeated again and again to test the max length handling of the contact form."
    And user submits the contact form
    Then success message should be displayed on contact form
