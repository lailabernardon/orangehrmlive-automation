package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"definitions"},
        plugin = {
                "pretty",
                "html:target/cucumber-html-reports",
                "json:target/cucumber-reports/Cucumber.json"
        },
        monochrome = true
)
public class CucumberRunnerTests {
}
