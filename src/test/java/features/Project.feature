Feature: Search and place the order for Product

Scenario: Search Experience for product search in both hpme and offers page 
Given user is on GreenCart page
When  user searched with Shortname "Tom" and extract actucal name of product
Then  user searched for "Tom" Shortname in offers page 
 And validate product name in offers page matches with landing page 