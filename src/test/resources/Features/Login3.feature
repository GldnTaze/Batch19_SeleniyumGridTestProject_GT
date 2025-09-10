
Feature: Login Tests -4

  Scenario: Positive Login Test -5
    Given The user is on the login page
    When The user enters valid credentials "hgezer@gmail.com" and "Hg12345678"
    Then The user should be able to see "Hasan Gezer" on the dashboard page

  Scenario: Positive Login Test -6
    Given The user is on the login page
    When The user enters valid credentials "rosa@test.com" and "Test123456"
    Then The user should be able to see "Rosa" on the dashboard page

  Scenario: Positive Login Test -7
    Given The user is on the login page
    When The user enters valid credentials "leeroyjenkins@email.com" and "1234.Asdf"
    Then The user should be able to see "Leeroy" on the dashboard page