package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features= { "./Features_file/LoginFeature.feature"} ,
		             glue= {"StepDefinition"}  , 		             
		             dryRun=false ,
		             monochrome=true,
		      //       tags= "@smoke" ,
		             plugin={"pretty" , "html:target/openkart.html"}

		         )
 

public class Run extends AbstractTestNGCucumberTests
{

}
