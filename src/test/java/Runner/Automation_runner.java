package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		          features= {"./src/test/java/features/Automation_project.feature"} ,
                  glue={"stepDefinitions"},
                  monochrome=true,
            tags ="@Subhash",
                 
                  plugin= {"pretty","html:target/Automation_project.html"}
                 )


public class Automation_runner  extends AbstractTestNGCucumberTests
{

}
