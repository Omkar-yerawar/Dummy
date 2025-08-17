package testrunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources",      // Path to your .feature file(s)
    glue = {"stepdefinitions", "Hooks"},                     // Package containing step definition classes
    plugin = {"pretty", "html:target/cucumber-report.html"} // Report generation
                                    // Change to true to check mapping without running steps
)


public class Test1 {

}
