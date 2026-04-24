@api
Feature: Product API

  As an API consumer
  The product endpoint needs to return correct product catalog data and handle unsupported requests consistently
  So that product retrieval and invalid request behavior can be verified reliably

  Background:
    Given the product API endpoint has been configured

  @positive @tc-product-api-001-api-returns-the-product-catalog-successfully-for-a-valid-get-request
  Scenario: TC_Product_API_001 API returns the product catalog successfully for a valid GET request
    When a product request is submitted with a valid GET method
    Then the product API response contains a product catalog

  @positive @tc-product-api-002-api-returns-each-product-with-all-required-fields-in-the-product-catalog
  Scenario: TC_Product_API_002 API returns each product with all required fields in the product catalog
    When a product request is submitted with a valid GET method
    Then each product in the product API response contains all required fields

  @positive @tc-product-api-003-api-returns-each-product-category-with-the-expected-nested-structure
  Scenario: TC_Product_API_003 API returns each product category with the expected nested structure
    When a product request is submitted with a valid GET method
    Then each product category in the product API response contains the expected nested structure

  @positive @tc-product-api-004-api-returns-product-fields-with-usable-baseline-values
  Scenario: TC_Product_API_004 API returns product fields with usable baseline values
    When a product request is submitted with a valid GET method
    Then each product in the product API response contains usable baseline field values

  @negative @tc-product-api-005-api-returns-a-business-error-response-for-an-unsupported-post-request
  Scenario: TC_Product_API_005 API returns a business error response for an unsupported POST request
    When a product request is submitted with an unsupported POST method
    Then the product API response contains a business error message for the unsupported request