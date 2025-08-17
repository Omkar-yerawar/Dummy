Feature: Instagram Login

  Scenario: Successful login with valid credentials
    Given I launch the browser and open the Instagram login page
    When I enter the username "Admin"
    And I enter the password "Admin@123"
    And I click the login button
    Then I should be redirected to the Instagram home page