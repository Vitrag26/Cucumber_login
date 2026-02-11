package CucumberRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features="featurfile",
glue = "StepDefination",
plugin={"html:Reports/test.html","pretty"},
//tags="@smoke",
dryRun=true		)
public class Cucumberrunnner {

}
