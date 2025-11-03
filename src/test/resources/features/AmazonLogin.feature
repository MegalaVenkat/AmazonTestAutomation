@Regression_Login
Feature: Amazon Application

  Scenario Outline: Amazon E2E Login journey for <Description>
    Given I am in Amazon main site
    And I click the "SignIn_BTN" on the "Amazon_HomePage"
    Then I verify the text of the following fields on the "Amazon_LoginPage"
      | fieldName          | fieldText                 |
      | Amazon_LoginHeader | Sign in or create account |
    And I enter the value "<Username>" into the "Username_TXT" on the "Amazon_LoginPage"
    And I click the "Continue_BTN" on the "Amazon_LoginPage"
    And I enter the value "<Password>" into the "Password_TXT" on the "Amazon_LoginPage"
    And I click the "Login_BTN" on the "Amazon_LoginPage"
    Then I verify the text of the following fields on the "Amazon_HomePage"
      | fieldName         | fieldText     |
      | Amazon_WelcomeTXT | Hello, <Name> |
    Examples:
      | Description | Username                           | Password   | Name  |
      | Valid Login | Rohitmegalapanchatcharam@gmail.com | Rohit@2617 | Rohit |
