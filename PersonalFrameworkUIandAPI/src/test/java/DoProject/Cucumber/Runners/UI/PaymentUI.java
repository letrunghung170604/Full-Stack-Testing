package DoProject.Cucumber.Runners.UI;

import DoPrepare.Commons.UiRunContext;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = "src/test/java/DoProject/Cucumber/Features/UI/PaymentUI.feature",
        glue = {
                "DoProject.Cucumber.StepDefinitions.UI",
                "DoPrepare.Hooks"
        },
        plugin = {
                "html:target/cucumber-results/ui/PaymentUI.html",
                "json:target/cucumber-results/ui/PaymentUI.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "DoPrepare.Listeners.CucumberListener"
        },
        monochrome = true,
        publish = false
)
public class PaymentUI extends AbstractTestNGCucumberTests {

    @BeforeClass(alwaysRun = true)
    @Parameters({"browserType", "webURL"})
    public void setUiRunContext(@Optional("chrome") String browserType,
                                @Optional("https://automationexercise.com") String webURL) {
        UiRunContext.setBrowserType(browserType);
        UiRunContext.setWebURL(webURL);
    }

    @AfterClass(alwaysRun = true)
    public void clearUiRunContext() {
        UiRunContext.clear();
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}