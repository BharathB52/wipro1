@ui @smoke
Feature: Guest browsing on the StayCheck hotel website

  Scenario: Home page loads and lists available rooms
    Given I open the hotel home page
    Then the page title should contain "Restful-booker"
    And at least 1 room should be listed
