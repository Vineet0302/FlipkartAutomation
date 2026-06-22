
    Feature: Flipkart mobile filter validation

  Scenario: Search mobile, apply Apple and Motorola filters, set max price 20000, and open first product
    Given user launches Flipkart website
    When user searches for "mobile"
    And user applies Apple and Motorola brand filters
    And user applies max price filter 20000
    And user clicks the first available product
    Then product page should open successfully