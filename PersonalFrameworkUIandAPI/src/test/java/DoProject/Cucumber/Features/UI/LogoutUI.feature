@ui
Feature: Logout UI


  As an authenticated website user
  The logout flow needs to terminate the authenticated session correctly
  So that unauthenticated UI state is restored and protected access is no longer usable

  Background:
    Given valid registered credentials are submitted on the Login page

  @positive @tc-logout-ui-001-user-logs-out-successfully-from-the-header
  Scenario: TC_Logout_UI_001 User logs out successfully from the header
    When Logout is clicked from the header
    Then the user is redirected to the Login page
    And the Login page displays the section title "Login to your account"
    And the Email Address field is displayed
    And the Password field is displayed
    And the Login button is displayed
    And the authenticated header state is not displayed

  @positive @tc-logout-ui-002-user-can-log-out-from-the-products-page
  Scenario: TC_Logout_UI_002 User can log out from the Products page
    When the user navigates to the Products page
    Then the header displays "Logout"
    And the Logout button is enabled
    When Logout is clicked from the header
    Then the user is redirected to the Login page
    And the Login page displays the section title "Login to your account"
    And the Email Address field is displayed
    And the Password field is displayed
    And the Login button is displayed
    And the authenticated header state is not displayed

  @negative @tc-logout-ui-003-protected-checkout-page-access-is-blocked-after-logout
  Scenario: TC_Logout_UI_003 Protected Checkout page access is blocked after logout
    When Logout is clicked from the header
    And the user navigates directly to the Checkout page URL
    Then the user is redirected to the Login page
    And the Login page displays the section title "Login to your account"
    And the Email Address field is displayed
    And the Password field is displayed
    And the Login button is displayed
    And the authenticated header state is not displayed

  @negative @tc-logout-ui-004-browser-back-does-not-restore-authenticated-header-state-after-logout
  Scenario: TC_Logout_UI_004 Browser Back does not restore authenticated header state after logout
    When Logout is clicked from the header
    And the browser Back button is clicked
    And the page is refreshed
    Then the authenticated header state is not displayed