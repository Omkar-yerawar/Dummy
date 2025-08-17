package testRunner;

import org.testng.annotations.Test;

import io.cucumber.junit.CucumberOptions;
import 


io.cucumber.testng.AbstractTestNGCucumberTests;



@Test
@CucumberOptions(features= {"D:\\New folder\\Sample\\src\\test\\resources\\Facebook.feature"},
glue= {"stepdefinitions"})
//tags= "@Smoke")
public class runner extends AbstractTestNGCucumberTests{

}
