@ui
Feature: Login UI

  As a website user
  The login page needs to handle valid and invalid login attempts correctly
  So that authentication, validation, and error feedback are displayed consistently

  Background:
    Given the Login page has been opened

  @positive @tc-login-ui-001-user-logs-in-successfully-with-valid-registered-credentials
  Scenario: TC_Login_UI_001 User logs in successfully with valid registered credentials
    When valid registered credentials are submitted on the Login page
    Then the user is redirected to the home page
    And the header displays "Logout"
    And the header displays "Delete Account"
    And the header displays "Logged in as Hung Le"
    And no login error message is displayed

  @negative @tc-login-ui-002-login-is-blocked-when-email-address-is-empty
  Scenario: TC_Login_UI_002 Login is blocked when Email Address is empty
    When the Login form is submitted without an email and with any password
    Then the user remains on the Login page
    And the Email Address field shows the browser validation message "Please fill out this field."
    And the authenticated header state is not displayed

  @negative @tc-login-ui-003-login-is-blocked-when-password-is-empty
  Scenario: TC_Login_UI_003 Login is blocked when Password is empty
    When the Login form is submitted with a valid email and without a password
    Then the user remains on the Login page
    And the Password field shows the browser validation message "Please fill out this field."
    And the authenticated header state is not displayed

  @negative @tc-login-ui-004-login-is-blocked-when-email-address-does-not-contain-at-symbol
  Scenario: TC_Login_UI_004 Login is blocked when Email Address does not contain @
    When the Login form is submitted with an email address that does not contain "@"
    Then the user remains on the Login page
    And the Email Address field shows the browser validation message "Please include an '@' in the email address."
    And the authenticated header state is not displayed

  @negative @tc-login-ui-005-login-is-blocked-when-email-address-has-no-domain-after-at-symbol
  Scenario: TC_Login_UI_005 Login is blocked when Email Address has no domain after @
    When the Login form is submitted with an email address ending with "@"
    Then the user remains on the Login page
    And the Email Address field shows the browser validation message "Please enter a part following '@'."
    And the authenticated header state is not displayed

  @negative @tc-login-ui-006-application-shows-business-error-for-incorrect-credentials
  Scenario: TC_Login_UI_006 Application shows business error for incorrect credentials
    When the Login form is submitted with a registered email address and an incorrect password
    Then the user remains on the Login page
    And the login error message is "Your email or password is incorrect!"
    And the authenticated header state is not displayed

  @positive @tc-login-ui-007-login-page-displays-required-ui-elements-correctly
  Scenario: TC_Login_UI_007 Login page displays required UI elements correctly
    Then the Login page displays the section title "Login to your account"
    And the Email Address field is displayed and enabled
    And the Password field is displayed and enabled
    And the Login button is displayed

  @negative @tc-login-ui-008-login-is-blocked-when-both-email-address-and-password-are-empty
  Scenario: TC_Login_UI_008 Login is blocked when both Email Address and Password are empty
    When the Login form is submitted without an email and password
    Then the user remains on the Login page
    And the Email Address field shows the browser validation message "Please fill out this field."
    And the authenticated header state is not displayed