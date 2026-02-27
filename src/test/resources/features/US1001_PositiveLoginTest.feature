@smoke @us01
Feature: US1001 Positive Login Test

  Scenario: TC01 Positive Login Test with Email
    Given user navigates to "URL" page
    And user clicks the login link
    Then user enters "ValidEmail" as email
    And user enters "ValidPassword" as password
    And user clicks the login button
    Then user verifies successful login
    And user closes the page

  Scenario: TC02 Positive Login Test with Username
    Given user navigates to "URL" page
    And user clicks the login link
    Then user enters "ValidUsername" as username
    #And user enters "ValidPassword" as password
    And user clicks the login button
    Then user verifies successful login
    And user closes the page