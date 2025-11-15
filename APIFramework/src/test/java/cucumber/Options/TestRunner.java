package cucumber.Options;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/features",         // Path to your .feature files
    glue = {"stepDefinations"},                  // Step definitions package
    plugin = {
        "pretty",
        "json:target/jsonReports/cucumber-report.json",  // ✅ FIXED
        "html:target/htmlReports"                        // Optional HTML report
    }
)
public class TestRunner {

}
