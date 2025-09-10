
Feature: Login Tests -1
  @wip
  Scenario: Positive Login Test -1
    Given The user is on the login page
    When The user enters valid credentials "vildansenih@gmail.com" and "Senih.1453"
    Then The user should be able to see "gulden" on the dashboard page

  Scenario: Positive Login Test -2
    Given The user is on the login page
    When The user enters valid credentials "rosa@test.com" and "Test123456"
    Then The user should be able to see "Rosa" on the dashboard page

  Scenario: Positive Login Test -3
    Given The user is on the login page
    When The user enters valid credentials "leeroyjenkins@email.com" and "1234.Asdf"
    Then The user should be able to see "Leeroy" on the dashboard page

  Scenario: Positive Login Test -4
    Given The user is on the login page
    When The user enters valid credentials "user33@test.com" and "Test123456"
    Then The user should be able to see "User33" on the dashboard page