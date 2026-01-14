Feature: Signup functionality
  As a user I want to create an account
  so that I can log in and access the dashboard

  Background:
    Given user is on Signup page

  Scenario Outline: Signup with different credential combinations
    When user create an account  with "<username>","<email>" and "<password>"
    Then "<outcome>" should be displayed





    Examples:
    |username |email |password |outcome|
    | here    | here@gmail.com |here |Dashboard       |
    | user1    | user1@gmail.com |user1  |Dashboard    |
    |          |          |              |validation error |