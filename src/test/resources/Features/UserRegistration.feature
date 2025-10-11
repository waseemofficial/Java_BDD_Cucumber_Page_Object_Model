Feature: New User Registration

  Scenario: Validate new user is able to view after clicking on new Registration
    Given User navigates to Registration page
    When User successfully enters Registration details
    Then User should be able to view the Registration successfull page