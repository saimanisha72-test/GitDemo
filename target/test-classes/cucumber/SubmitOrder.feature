Feature: Purchase the Order from Ecommerce Website
I want to use this template for my feature file

Background:
Given I landed on Ecommerce page

@Regression
Scenario Outline: Postive Test Submitting the Order
Given logged in with username <name> and password <password>
When add product <productName> from the cart
And checkout <productName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmationPage

Examples:
| name                         | password  | productName |
| agentproductmanager@gmail.com | Test@1234 | ADIDAS ORIGINAL      |