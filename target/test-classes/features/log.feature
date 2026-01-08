Feature: Test Automation Practice Site Scenarios

  Scenario: Fill out and submit the contact form
    Given the user launches the browser and opens the naukari site 
    When user should be enter with "subhashhogale2@gmail.com" and pass "8446017389"
    And the user clicks the Submit button
    Then naukari home page should be open
    And user should be logout
    
    
    
