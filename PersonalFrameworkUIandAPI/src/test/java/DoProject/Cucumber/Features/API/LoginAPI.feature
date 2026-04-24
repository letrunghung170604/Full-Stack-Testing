@api
Feature: Login API

  As an API consumer
  The login verification endpoint needs to return correct results
  So that valid and invalid login requests are handled consistently

  Background:
    Given the login API endpoint has been configured

  @positive @tc-login-api-001-api-verifies-login-successfully-with-valid-registered-credentials
  Scenario: TC_Login_API_001 API verifies login successfully with valid registered credentials
    When a login request is submitted with valid registered credentials
    Then the login response code is 200
    And the login response message is "User exists!"

  @negative @tc-login-api-002-api-returns-bad-request-when-email-parameter-is-missing
  Scenario: TC_Login_API_002 API returns bad request when email parameter is missing
    When a login request is submitted without an email
    Then the login response code is 400
    And the login response message is "Bad request, email or password parameter is missing in POST request."

  @negative @tc-login-api-003-api-returns-bad-request-when-password-parameter-is-missing
  Scenario: TC_Login_API_003 API returns bad request when password parameter is missing
    When a login request is submitted without a password
    Then the login response code is 400
    And the login response message is "Bad request, email or password parameter is missing in POST request."

  @negative @tc-login-api-004-api-returns-bad-request-when-both-email-and-password-parameters-are-missing
  Scenario: TC_Login_API_004 API returns bad request when both email and password parameters are missing
    When a login request is submitted without an email and password
    Then the login response code is 400
    And the login response message is "Bad request, email or password parameter is missing in POST request."

  @negative @tc-login-api-005-api-returns-user-not-found-response-for-incorrect-password-of-an-existing-user
  Scenario: TC_Login_API_005 API returns user-not-found response for incorrect password of an existing user
    When a login request is submitted with an existing email and an incorrect password
    Then the login response code is 404
    And the login response message is "User not found!"

  @negative @tc-login-api-006-api-returns-user-not-found-response-for-a-non-existing-user
  Scenario: TC_Login_API_006 API returns user-not-found response for a non-existing user
    When a login request is submitted with a non-existing email
    Then the login response code is 404
    And the login response message is "User not found!"

  @negative @tc-login-api-007-api-returns-bad-request-when-email-parameter-is-present-but-empty
  Scenario: TC_Login_API_007 API returns bad request when email parameter is present but empty
    When a login request is submitted with an empty email
    Then the login response code is 404
    And the login response message is "User not found!"

  @negative @tc-login-api-008-api-returns-bad-request-when-password-parameter-is-present-but-empty
  Scenario: TC_Login_API_008 API returns bad request when password parameter is present but empty
    When a login request is submitted with an empty password
    Then the login response code is 404
    And the login response message is "User not found!"

  @negative @tc-login-api-009-api-returns-bad-request-when-both-email-and-password-parameters-are-present-but-empty
  Scenario: TC_Login_API_009 API returns bad request when both email and password parameters are present but empty
    When a login request is submitted with an empty email and password
    Then the login response code is 404
    And the login response message is "User not found!"