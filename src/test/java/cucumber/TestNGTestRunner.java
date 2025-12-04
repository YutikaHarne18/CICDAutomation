	package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// To run your cucumber file you have to either depend upon testNg or junit

@CucumberOptions(features= "src/test/java/cucumber", glue="YutikasProject.stepdefinition"
,monochrome=true,tags = "@Regression",plugin= {"html:target/cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{

}
