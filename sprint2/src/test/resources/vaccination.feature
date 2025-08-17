Feature: Vaccination Page Login Test

Background:
  Given Open the application with browser

Scenario: Registration with valid details
  When enter details
  	|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  	|Omkar|xyz@gmail.com|22|9022998610|Pune|male|121212121212| normal | normal |
  And click on submit
  Then verify message 
  
Scenario: Registration with empty email
  When enter details
  	|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  	|Omkar||22|9022998610|Pune|male|121212121212| normal | normal |
  And click on submit
  Then verify empty email error message 
  
  
Scenario: Registration with empty age
  When enter details
  	|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  	|Omkar|xyz@gmail.com||9022998610|Pune|male|121212121212| normal | normal |
  And click on submit
  Then verify empty age error message 
  
  
  
Scenario: Registration with empty aadhar
  When enter details
  	|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  	||xyz@gmail.com||9022998610|Pune|male|| normal | normal |
  And click on submit
  Then verify empty aadhar error message 
  
Scenario: Registration with empty gender
  When enter details
  	|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  	||xyz@gmail.com||9022998610|Pune||121212121212| normal | normal |
  And click on submit
  Then verify empty gender error message
  
Scenario: Registration with non-numerical age
	When enter details
		|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  		|Omkar|xyz@gmail.com|twenty|9022998610|Pune|male|121212121212| normal | normal |
	And click on submit
	Then verify invalid age error message


Scenario: Registration with non-numerical age
	When enter details
		|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  		|Omkar|xyz@gmail.com|22|9022998610|Pune|male|12121| normal | normal |
	And click on submit
	Then verify invalid aadhar error message

Scenario: Registration with invalid email format 
	When enter details
		|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  		|Omkar|xyzabcd|22|9022998610|Pune|male|12121| normal | normal |
	And click on submit
	Then verify invalid email format error message

Scenario: Registration with non-numerical aadhar 
	When enter details
		|name|email|age|mobile|address|gender|aadhar|sugarLevel|BP|
  		|Omkar|xyzabcd|22|9022998610|Pune|male|1234ABCD5678| normal | normal |
	And click on submit
	Then verify invalid email format error message
 
Scenario: Registration with only required fields 
	When enter details
		|name|   email        |age   |mobile|address|gender|aadhar      |sugarLevel|BP|
  		|Omkar|xyz@gmail.com |22    |      |        |male |1234ABCD5678|          |  |
	And click on submit
	Then verify registration with only required fields
	
	Scenario: Registration with special characters in name
  When enter details
  	|name     |email         |age|mobile     |address|gender|aadhar       |sugarLevel|BP     |
  	|Omkar@#% |xyz@gmail.com |22 |9022998610 |Pune   |male  |121212121212 |normal     |normal |
  And click on submit
  Then verify invalid name error message

Scenario: Registration with extremely large age
  When enter details
  	|name  |email         |age|mobile     |address|gender|aadhar       |sugarLevel|BP     |
  	|Omkar |xyz@gmail.com |999|9022998610|Pune   |male  |121212121212 |normal     |normal |
  And click on submit
  Then verify invalid age range error message
