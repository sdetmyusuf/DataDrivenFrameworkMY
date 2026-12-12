Feature: Register a new user here
  Scenario: Register a new user
    Given I am on the registration page
    When I fill in the registration form with valid data
    And I submit the registration form
    Then I should see a confirmation message indicating successful registration