package Test_Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions( features = "src/test/Resource/",
glue = "Stepdef",
plugin = {"pretty", "html:target/cucmber-reports/test1.html"}
)

public class junitrunner extends AbstractTestNGCucumberTests{

}
