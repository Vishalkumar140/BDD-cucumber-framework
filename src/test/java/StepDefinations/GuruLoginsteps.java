package StepDefinations;

import PageObjects.Guruloginpage;
import PageObjects.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

public class GuruLoginsteps extends BaseClass {

     @Given("User launch chrome browser")
    public void user_launch_chrome_browser() {
        WebDriverManager.chromedriver().setup();
        guruloginpage = new Guruloginpage(driver);
        driver.manage().window().maximize();
    }

    @When("User open the URL {string}")
    public void user_open_the_URL(String url) {
        driver.get(url);

    }

    @When("User enter the email {string} and Password {string}")
    public void user_enter_the_email_and_Password(String userid, String pwd) throws InterruptedException {
        Thread.sleep(5000);
        guruloginpage.EnterUserID(userid);
        guruloginpage.Enterpassword(pwd);

    }

    @When("Click on login button")
    public void click_on_login_button() {
        guruloginpage.Clicksubmitbtn();
    }

    @Then("Page title should be {string}")
    public void page_title_should_be(String acutal) {
        String actual = driver.getTitle();
        System.out.println("Page title is:" + actual);
    }

    @When("User click on New Customer link")
    public void user_click_on_New_Customer_link() throws InterruptedException {
        Thread.sleep(5000);
        guruloginpage.Add_new_customer();
    }

    @And("User enter customer name {string}")
    public void user_enter_customer_name(String name) {
        guruloginpage.Enter_customer_name(name);
    }

    @And("User click on gender")
    public void user_click_on_gender() {
        guruloginpage.Gender();
    }

    @When("user selects date of birth using javascript as {string}")
    public void user_selects_date_of_birth_using_javascript_as(String dob) {
        guruloginpage.setDateOfBirthUsingJS(dob);
    }

    @And("User enter address {string}")
    public void user_enter_address(String address) {
        guruloginpage.Enter_address_field(address);
    }

    @When("User enter city {string}")
    public void user_enter_city(String city) {
        guruloginpage.Enter_city_field(city);
    }

    @And("User enter state {string}")
    public void user_enter_state(String state) {
        guruloginpage.Enter_state_field(state);
    }

    @And("User enter pin {string}")
    public void user_enter_pin(String pin) {
        guruloginpage.Enter_pin_field(pin);
    }

    @And("User enter mobile number {string}")
    public void user_enter_mobile(String mobile) {
        guruloginpage.Enter_mobile_no_field(mobile);
    }

    @And("User enter email {string}")
    public void user_enter_email(String email) {
        guruloginpage.Enter_emailid_field(email);
    }

    @And("User enter password {string}")
    public void user_enter_password(String pwd) {
        guruloginpage.Enter_password_field(pwd);
    }

    @And("Click on submit button")
    public void Click_on_submit_button() {
        guruloginpage.click_submit_new_customer_btn();
    }

    @When("user accepts the alert")
    public void user_accepts_the_alert() throws InterruptedException {
        Thread.sleep(5000);
        guruloginpage.acceptAlert();
    }

    @Then("Close the browser")
    public void close_the_browser() throws InterruptedException {
        Thread.sleep(5000);
        driver.quit();

    }
}
