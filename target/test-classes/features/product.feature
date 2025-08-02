Feature: DaburShop End-to-End Tests

  Background:
    Given the user is on the DaburShop homepage
    Then the DaburShop homepage should be loaded

  # === home ===
  Scenario: Verify Dabur logo is visible and correct
    Then the Dabur logo should be visible
    And the Dabur logo alt text should be correct


  Scenario: Track Order icon flow
    When the user clicks the Track Order icon
    Then the Track Order page should open
    When the user clicks the Bootstrap logo to return home

  Scenario: Cart icon open and close flow
    When the user clicks the Cart icon
    Then the Cart drawer should open
    When the user closes the Cart popup
    And the user clicks the Dabur logo
    
  Scenario: Announcement bar header color should be correct
  Then the announcement bar background color should be "#000000"
  Scenario: Verify announcement bar text content
  Then the announcement bar text should contain "Prepaid Orders"

  # === SEARCH ===
  Scenario Outline: Search box works for multiple keywords
    Then the search box should be enabled
    When the user searches for "<term>"
    Then the Product page should be visible

    Examples:
      | term           |
      | paste          |
      | honey          |
      | chyawanprash   |
      | Babycare       |



  # === PRODUCT + CART ===
  Scenario: Search paste, open product, verify image & add to cart

    When the user searches for "paste"
    Then the Product page should be visible
    When the user clicks the first product
    Then the product detail page should be visible  
    When the user clicks the bundle add button
    When the user clicks View Cart


  Scenario: Select Sort By and verify sort works
    When the user searches for "honey"
    Then the Product page should be visible
    When the user selects "Price, low to high" in Sort By
   # === FOOTER NAVIGATION ===
  Scenario: From Honey listing, navigate back to homepage, scroll footer and click About Us
    When the user searches for "honey"
    Then the Product page should be visible
    When the user navigates back to the DaburShop homepage
    And the user scrolls to the page bottom
    When the user clicks the About Us link
    Then the About Us page should be visible
    When the user navigates back to the DaburShop homepage
 

 
 