@ui @regression
Feature: Admin panel authentication

  @smoke
  Scenario: Admin logs in with valid credentials
    Given I open the admin login page
    When I log in to the admin panel as "admin" with password "password"
    Then the admin dashboard should be displayed

  Scenario Outline: Admin login is rejected for invalid credentials
    Given I open the admin login page
    When I log in to the admin panel as "<username>" with password "<password>"
    Then a login error should be displayed

    Examples:
      | username | password   |
      | admin    | wrongpass  |
      | hacker   | password   |
      | admin    | 12345      |
