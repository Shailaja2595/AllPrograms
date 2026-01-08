Feature: Application Login

Background:

When launch the browser from config variables
And hit the home page url of banking site

@MobileTest @NetBanking
Scenario: user page default login

Given user  is on netbanking landing page 
When user  login application with "user" and "4558"
Then HomePage is displayed
And cards are display

@SmokeTest @RegressionTest @Mortgage
Scenario Outline: Mortage user page default login

Given user  is on netbanking landing page 
When user  login application with "<username>" and "<password>"
Then HomePage is displayed
And cards are display

Examples:
| username   | password |
| debituser  | hello123 |
| credituser | hii963   |



