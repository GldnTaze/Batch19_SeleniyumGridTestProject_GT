@wip
Feature: Login Tests -3

  Scenario Outline: Positive Login Tests with Outline
    Given The user is on the login page
    When The user enters valid credentials "<email>" and "<password>"
    Then The user should be able to see "<username>" on the dashboard page
    Examples:
      | email                   | password   | username    |
      | hgezer@gmail.com        | Hg12345678 | Hasan Gezer |
      | rosa@test.com           | Test123456 | Rosa        |
      | user33@test.com         | Test123456 | User33      |
      | mgezer@gmail.com        | Mg12345678 | Melih Gezer |