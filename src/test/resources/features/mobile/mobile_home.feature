@mobile
Feature: StayCheck on an Android phone (Appium + Chrome)

  Scenario: Home page renders on a mobile browser
    Given I open the hotel home page
    Then the page title should contain "Restful-booker"
    And at least 1 room should be listed
