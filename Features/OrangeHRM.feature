Feature:OrangeHRM Login
  Scenario:Successful Login with valid credentials
    Given User launch chrome browser
    When User open the URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And User enter the Email as "Admin" and Password as "admin123"
    And click on login button
    And Close the browser

  @SmokeTest
  Scenario Outline:Login Data Driven
    Given User launch chrome browser
    When User open the URL "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
    And User enter the Email as "<username>" and Password as "<password>"
    And click on login button
    And Close the browser

    Examples:
      | username | password  |
      | Admin    | admin123  |
      | Admin1   | admin1234 |
      | Admin2   | admin123  |







