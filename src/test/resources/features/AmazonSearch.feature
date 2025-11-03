@Regression
Feature: Amazon Application

  Scenario Outline: Amazon E2E Search journey for <Description>
    Given I am in Amazon main site
    And I click the "SearchBox_TXT" on the "Amazon_HomePage"
    And I enter the value "<SearchItem>" into the "SearchBox_TXT" on the "Amazon_HomePage"
    And I click the "Search_BTN" on the "Amazon_HomePage"
    Then I verify the text of the following fields on the "Amazon_ResultsPage"
      | fieldName           | fieldText          |
      | Amazon_ResultHeader | <ExpectedHeader>   |
      | Amazon_ResultItem   | <ExpectedItemName> |
    And I click the "FirstProduct_LNK" on the "Amazon_ResultsPage"
    Then I verify the text of the following fields on the "Amazon_ProductPage"
      | fieldName            | fieldText          |
      | Amazon_ProductTitle  | <ExpectedItemName> |
      | Amazon_AddToCart_BTN_TXT | Add to Cart        |
    And I click the "Amazon_AddToCart_BTN" on the "Amazon_ProductPage"
    Then I verify the text of the following fields on the "Amazon_CartPage"
      | fieldName           | fieldText          |
      | Amazon_CartHeader   | Added to Cart      |
    And I click the "Amazon_CartIcon" on the "Amazon_CartPage"
    Then I verify the text of the following fields on the "Amazon_CartPage"
      | fieldName           | fieldText          |
      | Amazon_CartItemName | <ExpectedItemName> |

    Examples:
      | Description       | SearchItem | ExpectedHeader | ExpectedItemName |
      | Search for iphone | iphone     | "iphone"       | iphone           |
