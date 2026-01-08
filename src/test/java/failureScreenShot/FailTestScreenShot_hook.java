package failureScreenShot;

import java.io.File;
import java.io.IOException;
import java.sql.DriverManager;
import java.util.logging.FileHandler;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


public class FailTestScreenShot_hook 
{
	
	 @Before
	    public void setUp() 
	 {
	        System.out.println("Launching browser...");
	        FailTestCase_Utility .initialize();
	      }

	    @After
	    public void tearDown(Scenario scenario) throws IOException 
	    {
	        if (scenario.isFailed())
	        {
	             byte[] screenshot = ((TakesScreenshot)FailTestCase_Utility.driver)
	                                .getScreenshotAs(OutputType.BYTES);
	             
	          //   File F=new File("./src/test/java/failureScreenShot/shailaja.png");
	             
	         //    org.openqa.selenium.io.FileHandler.copy(screenshot, F);
	    
	             scenario.attach(screenshot, "image/png", "Failed Screenshot");
	        }

	        System.out.println("Closing browser...");
	        FailTestCase_Utility.quit();
	    }
	
	
	
}
