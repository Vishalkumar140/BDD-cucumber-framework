package StepDefinations;

import PageObjects.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPageSteps {
    WebDriver driver;
     LoginPage loginPage;


  /*  @Given("Userr launch chrome browser")
    public void userr_launch_chrome_browser() {
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        loginPage=new LoginPage(driver);
        driver.manage().window().maximize();
    }

    @When("User open the URL {string}")
    public void user_open_the_URL(String string) {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }*/

    @When("User enter the Email as {string} and Password as {string}")
    public void user_enter_the_Email_as_and_Password_as(String uname, String password) throws InterruptedException {
        Thread.sleep(5000);
        loginPage.set_Username_field(uname);
        loginPage.set_Password_field(password);

    }

    @When("click on login button")
    public void click_on_login_button() {
        loginPage.click_Login_button();

    }

    /*@When("Close the browser")
    public void close_the_browser() throws InterruptedException {
        Thread.sleep(5000);
        driver.quit();
    }*/


}
