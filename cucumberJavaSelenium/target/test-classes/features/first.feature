Feature: Website Login

  Background:
    Given The website is launched
    And The user is on the homepage
    When The user navigates to the login page
    Then The login page should be displayed

  @RegressionTest @MobileTest
  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I click the login button
    Then I should be redirected to the dashboard

  @WebTest
  Scenario: Successful login with credential with variables
    Given I am on the login page
    When I enter username "Velu" and password "pass1"
    And I click the login button
    Then I should be redirected to the dashboard

  @SmokeTest @RegressionTest
  Scenario Outline: Successful login with credential as variable parameterization
    Given I am on the login page
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then I should be redirected to the dashboard

    Examples:
      | username | password |
      | Raman    | pass2    |
      | Soman    | pass3    |

  @RegressionTest
  Scenario: Successful login with credential with regex input
    Given I am on the login page
    When I enter username "username" and password 12345
  # When I enter username "username" and password 12345 combined regex
    And I click the login button
    Then I should be redirected to the dashboard

  # Data Driven testing - multiple input form data provided in the form of table in the feature file
  @APItest @SmokeTest
  Scenario: Successful signup
    Given I am on the signup page
    When I enter the following details
      | John               |
      | Doe                |
      | john.doe@vmail.com |
      | 1234567889         |
    And I click the signup button
    Then I should see a confirmation message
    And I should be redirected to the login page
