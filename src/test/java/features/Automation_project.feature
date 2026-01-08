Feature: Test Automation Practice Site Scenarios

   @Shailaja
  Scenario: Fill out and submit the contact form
    Given the user launches the browser and opens the automation practice site
    When the user fills out the contact form
      | Name    | Shailaja Khandekar     |
      | Email   | shailaja2595@gmail.com |
      | phone   |             7972924608 |
      | Address | pune                   |
    And the user clicks the Submit button
    Then a confirmation message should be displayed

  @Khandekar
  Scenario: Drag and drop an element
    Given user  is on Automation landing page
    When the user drags the source element and drops it on the target element
    Then the element should be dropped successfully
  
  @Subhash
  Scenario: Select an item from dropdown
    Given user  is on Automation landing page
    When the user selects "Japan" from the country dropdown
    Then the selected country should be "Japan"