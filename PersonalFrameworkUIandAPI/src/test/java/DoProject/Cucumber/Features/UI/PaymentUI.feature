@ui
Feature: Payment UI

  As a website user
  The payment page needs to handle valid and invalid payment attempts correctly
  So that access control, field validation, and submission behavior are enforced consistently

  @negative @tc-payment-ui-001-direct-access-to-payment-is-blocked-without-completed-checkout
  Scenario: TC_Payment_UI_001 Direct access to /payment is blocked without completed checkout
    Given the user has not completed the checkout prerequisites in the current session
    When the user navigates directly to the Payment page URL
    Then the Payment page is not usable
    And the user is redirected to an earlier step or shown an invalid state consistent with website behavior

  @positive @tc-payment-ui-002-payment-page-displays-the-required-form-after-completed-checkout
  Scenario: TC_Payment_UI_002 Payment page displays the required form after completed checkout
    Given the user has completed the checkout prerequisites and opened the Payment page
    Then the Payment page title is "Payment"
    And the Name on Card field is displayed and enabled
    And the Card Number field is displayed and enabled
    And the CVC field is displayed and enabled
    And the Expiry Month field is displayed and enabled
    And the Expiry Year field is displayed and enabled
    And the "Pay and Confirm Order" button is displayed and enabled

  @negative @tc-payment-ui-003-submission-is-blocked-when-all-required-fields-are-empty
  Scenario: TC_Payment_UI_003 Submission is blocked when all required fields are empty
    Given the user has completed the checkout prerequisites and opened the Payment page
    When the payment form is submitted with all required fields empty
    Then the user remains on the Payment page
    And submission does not proceed to the order confirmation page

  @negative @tc-payment-ui-004-submission-is-blocked-when-only-one-required-field-is-filled
  Scenario: TC_Payment_UI_004 Submission is blocked when only one required field is filled
    Given the user has completed the checkout prerequisites and opened the Payment page
    When only one required payment field is filled and the others remain empty
    Then the user remains on the Payment page
    And submission does not proceed to the order confirmation page

  @negative @tc-payment-ui-005-submission-is-blocked-when-one-required-field-is-empty
  Scenario: TC_Payment_UI_005 Submission is blocked when one required field is empty
    Given the user has completed the checkout prerequisites and opened the Payment page
    When valid payment details are entered except one required field
    Then the user remains on the Payment page
    And submission does not proceed to the order confirmation page

  @negative @tc-payment-ui-006-submission-is-blocked-when-two-required-fields-are-empty
  Scenario: TC_Payment_UI_006 Submission is blocked when two required fields are empty
    Given the user has completed the checkout prerequisites and opened the Payment page
    When valid payment details are entered except two required fields
    Then the user remains on the Payment page
    And submission does not proceed to the order confirmation page

  @negative @tc-payment-ui-007-name-on-card-validation
  Scenario: TC_Payment_UI_007 Name on Card validation
    Given the user has completed the checkout prerequisites and opened the Payment page
    When the Name on Card field is validated with empty, valid, numeric, and special-character inputs
    Then the payment form enforces Name on Card validation correctly

  @negative @tc-payment-ui-008-card-number-validation
  Scenario: TC_Payment_UI_008 Card Number validation
    Given the user has completed the checkout prerequisites and opened the Payment page
    When the Card Number field is validated with empty, valid, alphabetic, special-character, and spaced inputs
    Then the payment form enforces Card Number validation correctly

  @negative @tc-payment-ui-009-cvc-validation
  Scenario: TC_Payment_UI_009 CVC validation
    Given the user has completed the checkout prerequisites and opened the Payment page
    When the CVC field is validated with empty, valid, short, long, alphabetic, spaced, and special-character inputs
    Then the payment form enforces CVC validation correctly

  @negative @tc-payment-ui-010-expiration-date-validation
  Scenario: TC_Payment_UI_010 Expiration Date validation
    Given the user has completed the checkout prerequisites and opened the Payment page
    When the Expiration Date fields are validated with empty, valid, invalid-format, invalid-value, incomplete, and past-date inputs
    Then the payment form enforces Expiration Date validation correctly

  @positive @tc-payment-ui-011-valid-payment-details-place-the-order-successfully
  Scenario: TC_Payment_UI_011 Valid payment details place the order successfully
    Given the user has completed the checkout prerequisites and opened the Payment page
    When valid payment details are submitted
    Then the user is redirected to the order confirmation page
    And the page URL contains "/payment_done"
    And the page title is "Order Placed!"