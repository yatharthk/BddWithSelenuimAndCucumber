Feature: Search and place the order for Products

  @Offers
  Scenario Outline: Search Experience for products in both Home and Offers Page
    Given User is on GreenCart Landing Page
    When User search with short name "<SearchTerm>" and extracted  actual name of Product
    Then User searched for "<SearchTerm>" short name in offers page
    And validate product name in offers page matches with Landing page.

    Examples:
    |SearchTerm|
    | Tom |
#    | Beet |