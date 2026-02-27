@smoke
  Feature: US1002 Negative Login Test

    Scenario: TC03 Login should fail with invalid email and invalid password
      Given user navigates to "URL" page
      And user clicks the login link
      And user enters "InvalidEmail" as email
      And user enters "InvalidPassword" as password
      And user clicks the login button
      Then user verifies login was unsuccessful
      And user closes the page

    Scenario: TC04 Login should fail with invalid email and valid password
      Given user navigates to "URL" page
      And user clicks the login link
      And user enters "InvalidEmail" as email
      And user enters "ValidPassword" as password
      And user clicks the login button
      Then user verifies login was unsuccessful
      And user closes the page

    Scenario: TC05 Login should fail with valid email and invalid password
      Given user navigates to "URL" page
      And user clicks the login link
      And user enters "ValidEmail" as email
      And user enters "InvalidPassword" as password
      And user clicks the login button
      Then user verifies login was unsuccessful
      And user closes the page
