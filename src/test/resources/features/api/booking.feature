@api @regression
Feature: Booking API

  Background:
    Given the booking service is reachable

  @smoke
  Scenario: Room catalogue is available
    When I request the list of rooms
    Then the response status code should be 200

  @cleanup @smoke
  Scenario: Create a booking with valid guest details
    When I create a booking for room 1 with random guest details
    Then the response status code should be 201
    And the booking response should match schema "schemas/booking-create-schema.json"
    And the created booking should echo the guest details

  @cleanup
  Scenario: Admin can see a newly created booking and delete it
    Given I am authenticated as admin via API
    When I create a booking for room 1 with random guest details
    Then the response status code should be 201
    And the admin booking list for room 1 should contain the guest
    When I delete the created booking
    Then the booking should be removed

  Scenario Outline: Booking creation fails for invalid guest data
    When I create a booking with firstname "<first>" lastname "<last>" email "<email>" phone "<phone>"
    Then the response status code should be 400

    Examples:
      | first | last   | email              | phone       |
      | Jo    | Menon  | jo@staycheck.test  | 98765432101 |
      | Aarav | Iyer   | not-an-email       | 98765432101 |
      | Aarav | Iyer   | aarav@staycheck.io | 123         |
