$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("file:Features/Guru99Demo.feature");
formatter.feature({
  "name": "Guru99 Demo Login",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "Successfullogin and add customer",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@regression"
    }
  ]
});
formatter.step({
  "name": "User launch chrome browser",
  "keyword": "Given "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_launch_chrome_browser()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User open the URL \"https://demo.guru99.com/V4/\"",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_open_the_URL(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter the email \"mngr652590\" and Password \"rymurYh\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_the_email_and_Password(java.lang.String,java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Click on login button",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.click_on_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Page title should be \" Guru99 Bank New Customer Entry Page \"",
  "keyword": "Then "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.page_title_should_be(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User click on New Customer link",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_click_on_New_Customer_link()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter customer name \"john doe\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_customer_name(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User click on gender",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_click_on_gender()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "user selects date of birth using javascript as \"1998-01-30\"",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_selects_date_of_birth_using_javascript_as(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter address \"123 Main St\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_address(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter city \"New York\"",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_city(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter state \"NY\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_state(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter pin \"100001\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_pin(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter mobile number \"1234567890\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_mobile(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter email \"Test01@yopmail.com\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_email(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter password \"Test123\"",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_enter_password(java.lang.String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Click on submit button",
  "keyword": "And "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.Click_on_submit_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "user accepts the alert",
  "keyword": "When "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.user_accepts_the_alert()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Close the browser",
  "keyword": "Then "
});
formatter.match({
  "location": "StepDefinations.GuruLoginsteps.close_the_browser()"
});
formatter.result({
  "status": "passed"
});
});