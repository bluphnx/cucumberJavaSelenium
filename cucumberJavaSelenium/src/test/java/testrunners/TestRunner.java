package testrunners;

//import org.testng.annotations.BeforeSuite;

//import org.junit.runner.RunWith;
import io.cucumber.testng.*;

//@RunWith(CucumberOptions.class)
@CucumberOptions(
    features = "src/test/java/features",
    glue = "stepDefinitions",
    plugin = {
    		"pretty", 
    		"html:target/cucumber-report/CucumberTestReport.html",
    		"json:target/cucumber-report/CucumberTestReport.json"
//    		,"junit:target/cucumber-reports/CucumberTestReport.xml"
//			,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
           },
    monochrome = true
//    ,
//    tags = "@MobileTest"
//    tags = "@SmokeTest and @RegressionTest"
//    tags = "@SmokeTest or @RegressionTest"
//    tags = "not @RegressionTest"
)

public class TestRunner extends AbstractTestNGCucumberTests {
	

}
