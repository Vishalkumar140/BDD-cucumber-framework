package StepDefinations;

import PageObjects.Guruloginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

    WebDriver driver = new ChromeDriver();
    Guruloginpage guruloginpage;
}
