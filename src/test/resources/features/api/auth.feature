@api @regression
Feature: Authentication API

  @smoke
  Scenario: Valid admin credentials return an auth token
    When I log in to the API as "admin" with password "password"
    Then the response status code should be 200
    And an auth token should be issued

  Scenario: Invalid credentials are rejected
    When I log in to the API as "admin" with password "notthepassword"
    Then the login should be rejected as unauthorized
