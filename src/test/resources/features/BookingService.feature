Feature: To validate the Booking Service API endpoints with the given requests

  Scenario: To validate retrieving access token
    Given load the API configurations
    When I request an access token
    Then I should get a valid token

  Scenario: To validate adding a booking
    Given load the API configurations
    When I send booking details to add booking
    Then booking should be added successfully

  Scenario: To validate viewing all bookings
    Given load the API configurations
    When I view all bookings
    Then booking list should be displayed

  Scenario: To validate viewing booking by ID
    Given load the API configurations
    When I view booking with ID "3101"
    Then booking details should be displayed

  Scenario: To validate viewing bookings by train class
    Given load the API configurations
    When I view bookings by class "SLEEPER"
    Then bookings of that class should be displayed

  Scenario: To validate deleting booking by ID
    Given load the API configurations
    When I delete booking with ID "3101"
    Then booking should be deleted successfully