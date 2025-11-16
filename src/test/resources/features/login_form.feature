# UC-1: Test Login form with empty credentials:
Feature: Test Login form

  Scenario: Perform login with empty credentials
    Given I open login page

    When I type "any_credentials" into username field
    And I type "password" into password field
    And I clear both username and password fields
    And I click Login button

    Then I should see the error message with text "Epic sadface: Username is required"

# UC-2: Test Login form with credentials by passing Username:
  Scenario: Perform login with missing password
    Given I open login page

    When I type "any_credentials" into username field
    And I type "password" into password field
    And I clear the password field
    And I click Login button

    Then I should see the error message with text "Epic sadface: Password is required"

# UC-3: Test Login form with credentials by passing Username & Password:
  Scenario Outline: Login with valid credentials
    Given I open login page
    When I log in with "<username>" and "<password>"
    Then I should see the dashboard title "Swag Labs"

    Examples:
      | username                  | password       |
      | standard_user             | secret_sauce   |
      | problem_user              | secret_sauce   |
      | performance_glitch_user   | secret_sauce   |
      | error_user                | secret_sauce   |
      | visual_user               | secret_sauce   |

