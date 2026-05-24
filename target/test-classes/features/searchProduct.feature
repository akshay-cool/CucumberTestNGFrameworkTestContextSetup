Feature: Search and place the order for products
Scenario Outline: Search Experience for product search in both home and offers page

Given User is on GreenCart landing page
When user search with Shortname <Name> and extracted actual name of product
Then user searched for <Name> shortname in offers page to check if product exist
And validate product name in offers page matches with Landing Page

Examples:
|Name|
|Tom |
|Beet|