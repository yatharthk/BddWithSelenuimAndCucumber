Feature: Validate the quantity of selected product on Landing and checkout page

  @Checkout
  Scenario Outline: Place Order
    Given User is on GreenCart Landing Page
    When User search with short name "<SearchProduct>" and extracted  actual name of Product
    And User add "<quantity>" of the selected product to cart
    Then User proceeds to Checkout Page and validate the "<SearchProduct>" on checkout page
    And User promo code "<PromoCode>" is applied
    And User places the order

    Examples:
    |SearchProduct | quantity | PromoCode |
    |Tomato        |3         | PROMO_123 |
#    |Beetroot      |3         |