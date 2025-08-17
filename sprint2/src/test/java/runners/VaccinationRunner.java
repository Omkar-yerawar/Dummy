package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/", glue="sprint2", plugin = {"pretty","junit:target/cucumber-reports/Cucumber.xml"})
public class VaccinationRunner extends AbstractTestNGCucumberTests {

}
