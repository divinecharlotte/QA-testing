Feature: Login functionality
  As a registered user
  I want to log in
  So that I can access the dashboard

  Background:
    Given user is on login page

  Scenario Outline: Login with different credential combinations
    When user logs in with "<username>" and "<password>"
    Then "<outcome>" should be displayed

    Examples:
      | username | password | outcome          |
      | here    | here | Dashboard       |
      | wrong    | wrong123 | error message    |
      |          |          | validation error |
