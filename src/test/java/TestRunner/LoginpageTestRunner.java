package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features  ="C:\\Users\\Susheel Chandra\\IdeaProjects\\BDDcucumberFramework\\Features\\Guru99Demo.feature",
        glue ="StepDefinations",
        dryRun = false,
        //tags="@SmokeTest",
        plugin = {"pretty","html:test-output"}

)

public class LoginpageTestRunner {

}
