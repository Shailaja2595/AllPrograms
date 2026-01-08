import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(  features="src/test/java/features" ,
                   glue="stepDefinitions" ,
                   monochrome=true ,
                   dryRun=true

		
		)


public class GreenKart_TestNG_TestRunner extends AbstractTestNGCucumberTests
{
 
}
