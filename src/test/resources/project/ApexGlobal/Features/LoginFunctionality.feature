Feature: Login functionality

Scenario: Verify login with valid credentials
	Given the user is on the login Page
	When the user enters username and password
	And  the user clicks login button
	Then the user should be logged in successfully


Scenario: Verify login failure with invalid Username
	Given the user is on the login Page
	When the user enters invalid username and valid password
	And  the user clicks login button
	Then An error message should be displayed on login page

Scenario: Verify login failure with invalid Password
	Given the user is on the login Page
	When the user enters valid username and invalid password
	And  the user clicks login button
	Then An error message should be displayed on login page
