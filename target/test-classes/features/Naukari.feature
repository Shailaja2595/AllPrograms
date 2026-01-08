Feature: Naukri Profile Update

  Scenario: User login and updates resume on Naukri.com
    Given the user launches the browser and navigates to Naukri website
    When the user clicks on the Login button
    And the user enters valid credentials
      | email    | shailaja2595@gmail.com |
      | password | MySecurePassword123    |
    And the user clicks on the Submit button
   
    When the user navigates to the "View & Update Profile" section
    And the user uploads the updated resume file
    Then the resume should be uploaded successfully
