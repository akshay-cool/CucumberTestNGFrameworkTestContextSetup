Feature: Place the order for products
Scenario Outline: Search Experience for product search in both home and offers page

Given User is on GreenCart landing page
When user search with Shortname <Name> and extracted actual name of product
And added "3" items of selected product to the cart
Then user proceeds to checkout and validate the <Name> items in checkout page
And validate user has ability to enter promo code and place the order

Examples:
|Name|
|Tom |
|Beet|