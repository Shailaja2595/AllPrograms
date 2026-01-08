import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(   features="src/test/java/features",dryRun=true,

		            glue="stepDefinitions" ,
		            monochrome=true ,
		            	//  tags="@SmokeTest 
		                //  tags="@SmokeTest  and @RegressionTest "  
                        //  tags="@SmokeTest  or @RegressionTest "
		                    tags=  "not @RegressionTest "  ,
		              plugin= {"pretty","html:target/report.html",
		            		             "json:target/report.json"}                    
		)
		
public class TestNGRunner extends AbstractTestNGCucumberTests

{

}
