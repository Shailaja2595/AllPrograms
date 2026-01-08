package failureScreenShot;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(   features="src/test/java/failureScreenShot/failTestCase.feature",
glue="failureScreenShot" ,
monochrome=true,plugin= {"pretty","html:target/cumcumber.html"}

		
		)
public class runner extends AbstractTestNGCucumberTests {
	
	

}
