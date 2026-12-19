@hybrid @regression
Feature: End-to-end booking journey (UI action verified through API)

  @cleanup @smoke
  Scenario: A booking made through the website is stored in the backend
    Given I am authenticated as admin via API
    When I book a room through the website with random guest details
    Then the website should confirm the booking
    And the booking should be retrievable through the admin API

  Scenario: Admin credentials work consistently on API and UI
    Given I am authenticated as admin via API
    And I open the admin login page
    When I log in to the admin panel as "admin" with password "password"
    Then the admin dashboard should be displayed
