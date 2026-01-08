Feature: Amazon Portal - User Shopping Scenarios
  As an Amazon user
  I want to browse and manage products
  So that I can shop effectively on Amazon

  Scenario: Search for a product and verify search results
    Given user navigates to Amazon home page
    When user enters search term "laptop"

  Scenario: Add product to cart and verify cart item count
    Given user navigates to Amazon home page
    When user enters search term "USB cable"

