
Feature: Library Management Registor

Scenario Outline: Add the borrower details and verify result
Given Start the firefox browser and open the application
When check the title "<Title>"
When enter borrower details "<Name>" "<Type>" "<Date>" "<BookName>" "<BookAuthor>" "<BookCategory>"
Then register "<Name>"

Examples:
|Title             |Name  |Type  |Date      |BookName     |BookAuthor |BookCategory|
|LIBRARY MANAGEMENT|Ganesh|Member|15/06/2025|Atomic Habits|James Clear|Science     |
|LIBRARY MANAGEMENT|Mahesh|Non Member|15/06/2025|Pyschology of Money|Morgan Housel|Computer     |