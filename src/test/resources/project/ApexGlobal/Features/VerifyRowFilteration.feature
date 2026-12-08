Feature: Bill Payment functionality

Background: 
	Given the user is on the login Page
	When the user enters "john.doe" and "password123"
	And  the user clicks login button
	Then the user should be logged in successfully
	
Scenario Outline: Verify rows are filtered correctly
	Given the user is on the statement page
	When the user filters statment by account "<FilterByAccount>", transaction type "<TransactionType>", and category "<Category>"
	And the user sets the range amount between "<MinAmount>" and "<MaxAmount>"
	Then all displayed statement rows across all pages should match account "<FilterByAccount>", type "<TransactionType>", category "<Category>", and amount between "<MinAmount>" and "<MaxAmount>"
Examples:
|FilterByAccount | TransactionType | Category  | MinAmount | MaxAmount |
|SAVINGS		 |	All Types      | Utilities | 0		   | 1000      |
