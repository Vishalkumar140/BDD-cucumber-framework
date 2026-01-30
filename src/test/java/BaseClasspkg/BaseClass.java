package BaseClasspkg;

import config.Configreaders;
import org.openqa.selenium.WebDriver;

public class BaseClass {

    Configreaders read = new Configreaders();

    public String baseURL =read.getAppilcationURL() ;
    public String Username =read.getUsername();
    public String Password =read.getPassword();
    public static WebDriver driver;
}
