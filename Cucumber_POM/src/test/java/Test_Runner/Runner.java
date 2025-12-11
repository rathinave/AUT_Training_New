package Test_Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions( features = "src/test/resource",
                  glue = "Stepdef",
                  plugin = {"pretty","html:target/Cucumber_Report/Test1.html"}
		)
public class Runner extends AbstractTestNGCucumberTests {

}
