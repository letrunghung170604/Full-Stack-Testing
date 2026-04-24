package DoProject.Cucumber.Runners.API;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/java/DoProject/Cucumber/Features/API/LoginAPI.feature",
        glue = {
                "DoProject.Cucumber.StepDefinitions.API",
                "DoPrepare.Hooks"
        },
        plugin = {
                "html:target/cucumber-results/api/LoginAPI.html",
                "json:target/cucumber-results/api/LoginAPI.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "DoPrepare.Listeners.CucumberListener"
        },
        monochrome = true,
        publish = false
)
public class LoginAPI extends AbstractTestNGCucumberTests {

        @Override
        @DataProvider(parallel = false)
        public Object[][] scenarios() {
                return super.scenarios();
        }
}