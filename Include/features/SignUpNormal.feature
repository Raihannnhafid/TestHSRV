Feature: User Login
  As a user
  I want to log in to the application
  So that I can access the dashboard

  Scenario: Successful login with valid credentials
    Given the user opens the browser
    And the user navigates to "http://103.180.125.62:3880/#/"
    When the user enters the username "TestAccountKaryawan1"
    And the user enters the password "MHSUC33hkPmafw0ypYql4g=="
    And the user clicks the Login button
    Then the user should be redirected to the dashboard page