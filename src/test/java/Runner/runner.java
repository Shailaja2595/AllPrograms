package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(    features= {"./src/test/java/features/Naukari.feature"},
                     glue= {"stepDefinitions"},
                     monochrome=true,
                     plugin= {"pretty","html:target/cumcumber.html"}
		
		)

public class runner extends AbstractTestNGCucumberTests
{

}
