
.Feature: Validate the Panara bank login page

  #To write the sub requirement
  Scenario: Validate the Panara Bank with one set of the Username and Password.
    Given The user Launch the Panarabank Applicaton 
    When The user enter the username and password
    And The user click on the login button
    Then Validate the welcome message in home page
