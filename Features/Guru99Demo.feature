Feature:Guru99 Demo Login
@regression
  Scenario:Successfullogin and add customer
  Given User launch chrome browser
  When User open the URL "https://demo.guru99.com/V4/"
  And User enter the email "mngr652590" and Password "rymurYh"
  And Click on login button
  Then Page title should be " Guru99 Bank New Customer Entry Page "
  When User click on New Customer link
  And User enter customer name "john doe"
  And User click on gender
  When user selects date of birth using javascript as "1998-01-30"
  And User enter address "123 Main St"
  When User enter city "New York"
  And User enter state "NY"
  And User enter pin "100001"
  And User enter mobile number "1234567890"
  And User enter email "Test01@yopmail.com"
  And User enter password "Test123"
  And Click on submit button
  When user accepts the alert
  Then Close the browser


