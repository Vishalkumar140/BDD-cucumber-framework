package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    public WebDriver ldriver;

    public LoginPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
            }
   @FindBy(xpath="//input[@placeholder='Username']")
    WebElement usernamefield;

    @FindBy(xpath="//input[@placeholder='Password']")
    WebElement Passwordfield;

    @FindBy(xpath="//button[@type='submit']")
    WebElement loginbutton;

      public void set_Username_field(String uname)
    {
        usernamefield.clear();
        usernamefield.sendKeys(uname);

    }

    public void set_Password_field(String pwd)
    {
        Passwordfield.clear();
        Passwordfield.sendKeys(pwd);
    }
    public void click_Login_button()

    {
        loginbutton.click();
    }



}
