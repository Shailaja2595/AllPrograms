Feature: Application Login

Background:
Given setup  the entries in database
When launch the browser from config variables
And hit the home page url of banking site


@RegressionTest
Scenario: Admin page default login

Given user  is on netbanking landing page 
When user  login application with "admin" and "123"
Then HomePage is displayed
And cards are display

@MobileTest
Scenario: user page default login

Given user  is on netbanking landing page 
When user  login application with "user" and "4558"
Then HomePage is displayed
And cards are display

@SmokeTest @RegressionTest
Scenario Outline: Mortage user page default login

Given user  is on netbanking landing page 
When user  login application with "<username>" and "<password>"
Then HomePage is displayed
And cards are display

Examples:
|username|password|
|debituser|hello123|
|credituser|hii963|

@SmokeTest
Scenario: User Page deafult sign up

Given user is on practice landing page
When user signup into application
|shailaja|
|khandekar|
|shailaja2595@gmailcom|
|7982984608|
Then HomePage is displayed
And cards are display



