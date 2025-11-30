Feature: Login feature

  Scenario: Valid login
    Given user launches the application
    When user enters username "admin@yourstore.com" and password "admin"
    And user clicks on login button
    Then user should be navigated to home page
