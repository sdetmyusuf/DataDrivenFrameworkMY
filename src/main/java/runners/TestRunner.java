package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",   // Path to your .feature files
        glue = "stepdefs",                          // Package where step definitions are written
        plugin = {
                "pretty",                           // Console output
                "html:target/cucumber-report.html", // HTML report
                "json:target/cucumber-report.json"  // JSON report
        },
        monochrome = true,                          // Cleaner console output
        publish = true                              // Publishes report to cucumber.io
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No code needed here — TestNG + Cucumber handle execution
}
