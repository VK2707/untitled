Feature: Login

  Scenario: Login to the EY Application
    Given I open the login page
    When I enter username "Sanooja.Shanmuganathan@gds.ey.com" and password "Test123@"
    And I click the login button
    Then I should see the home page