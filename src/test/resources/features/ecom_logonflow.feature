Feature: User should be able to log in with valid credentials

  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click the login button
    Then I should be redirected to the dashboard page
    And I should see a welcome message with my username

  Scenario: Unsuccessful login with invalid credentials
    Given I am on the login page
    When I enter invalid username or password
    And I click the login button
    Then I should see an error message indicating invalid credentials