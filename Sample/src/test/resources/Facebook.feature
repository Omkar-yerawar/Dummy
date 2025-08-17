Feature:Login

@Smoke
Scenario: Login to facebook application
Given user wants to enter URL
When user enters valid <username> and <password>
Then click on login button
Then user should successfully login to application
Examples:
|username|password|
|admin	 |admin1  |

@Regression
Scenario:Invalid login to facebook application
Given user wants to enter the URL
When user enters invalid <username> and <password>
Then click on login button
Then user should successfully login to application
Examples:
|username|password|
|admin1	 |admin123|