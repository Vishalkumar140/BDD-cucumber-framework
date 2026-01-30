package PageObjects;

import io.cucumber.java.en.When;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Guruloginpage {
    public WebDriver ldriver;
    public JavascriptExecutor js;
    public Guruloginpage(WebDriver rdriver) {
        ldriver = rdriver;
        this.js = (JavascriptExecutor) rdriver;
        PageFactory.initElements(rdriver, this);

    }

    @FindBy(xpath="//input[@type='text' and @name='uid']")
    WebElement txtuserid;

    @FindBy(xpath="//input[@type='password']")
    WebElement txtpassword;

    @FindBy (xpath="//input[@type='submit']")
    WebElement submitbtn;

    @FindBy (xpath="//title[text()='Guru99 Bank New Customer Entry Page']")
    WebElement Pagetitle;

    @FindBy (xpath="//a[text()='New Customer']")
    WebElement newcustomerlink;

    @FindBy (xpath="//input[@name='name']")
    WebElement customername;

    @FindBy (xpath="//input[@value='m']")
    WebElement gendermale;

    @FindBy (xpath="//input[@type='date']")
    WebElement DOBfield;

    @FindBy(xpath="//textarea[@name='addr']")
    WebElement addressfield;

    @FindBy (xpath="//input[@name='city']")
    WebElement  cityfield;

    @FindBy (xpath="//input[@name='state']")
    WebElement statefield;

    @FindBy (xpath="//input[@name='pinno']")
    WebElement pinfield;

    @FindBy (xpath="//input[@name='telephoneno']")
    WebElement mobilenofield;

    @FindBy (xpath="//input[@name='emailid']")
    WebElement emailidfield;

    @FindBy (xpath="//input[@name='password']")
    WebElement passwordfield;

    @FindBy (xpath="//input[@value='Submit']")
    WebElement submitnewcustomerbtn;

    public void EnterUserID(String userid)
    {
        txtuserid.clear();
        txtuserid.sendKeys(userid);
    }

    public void Enterpassword(String userid)
    {
        txtpassword.clear();
        txtpassword.sendKeys(userid);
    }

    public void Clicksubmitbtn()
    {
        submitbtn.click();
    }

    public String getPagetitle()
    {
        return Pagetitle.getText();
    }

    public void Add_new_customer()
    {
        newcustomerlink.click();

    }

    public void Enter_customer_name(String cname)
    {
        customername.clear();
        customername.sendKeys(cname);
    }

    public void Gender()
    {
        gendermale.click();

    }

    public void setDateOfBirthUsingJS(String Dob)
    {
        js.executeScript(
                "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('change'));",
                DOBfield, Dob
        );
    }

    //Get DOB value
    public String getDOBValue() {
        return DOBfield.getAttribute("value");
            }

            //Address
    public void Enter_address_field(String address)
    {
        addressfield.click();
        addressfield.sendKeys(address);
    }



    public void Enter_city_field(String city)
    {
        cityfield.clear();
        cityfield.sendKeys(city);
    }

    public void Enter_state_field(String state)
    {
        statefield.clear();
        statefield.sendKeys(state);
    }

    public void Enter_pin_field(String pin)
    {
        pinfield.clear();
        pinfield.sendKeys(pin);
    }

    public void Enter_mobile_no_field(String mobilenumber) {
        mobilenofield.clear();
        mobilenofield.sendKeys(mobilenumber);

    }

    public void Enter_emailid_field(String emailid)
    {
        emailidfield.clear();
        emailidfield.sendKeys(emailid);
    }

    public void Enter_password_field(String pwd)
    {
        passwordfield.clear();
        passwordfield.sendKeys(pwd);
    }

    public void click_submit_new_customer_btn()
    {
        submitnewcustomerbtn.click();
    }

    public void acceptAlert() {
        Alert alert = ldriver.switchTo().alert();
        alert.accept();
    }

     }


























