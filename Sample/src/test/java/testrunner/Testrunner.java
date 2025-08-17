package testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"D:\\New folder\\Sample\\src\\test\\resources\\Facebook.feature"},
		glue= {"stepdefinitions"},
		tags= "@Smoke"
		)
public class Testrunner {

}
