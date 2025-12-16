Feature: Login functionality

  @Smoke
  Scenario: Valid login with correct credentials
    Given the user is on the BriBooks homepage
    When the user clicks on the Login/Signup button 
    And the user selects the "Username" login option
    And the user enters username "pras5657" and password "687777e716a7c"
    And the user clicks on the Login button
    And the user closes the login popup if it is displayed
    Then the user should be navigated to the dashboard

  @Negative
  Scenario Outline: Invalid login with incorrect credentials
    Given the user is on the BriBooks homepage
    When the user clicks on the Login/Signup button
    And the user selects the "Username" login option
    And the user enters username "<username>" and password "<password>"
    And the user clicks on the Login button
    Then an error message should be displayed

    Examples:
      | username  | password   |
      | pras5657  | 648787575  |

  @Validation
  Scenario: Attempt login with empty username and password fields
    Given the user is on the BriBooks homepage
    When the user clicks on the Login/Signup button
    And the user selects the "Username" login option
    And the user enters username "" and password ""
    And the user clicks on the Login button
    Then an error message should be displayed
