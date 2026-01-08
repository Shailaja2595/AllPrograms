package failureScreenShot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FailTestCase_Utility 
{  
	
	    public static WebDriver driver;

	    public static void initialize() 
	    {
	        driver = new ChromeDriver();
	        driver.get("https://www.google.com/");
	        driver.findElement(By.id("h"));
	        driver.manage().window().maximize();
	    }

	    public static void quit() 
	    {
	        if (driver != null) 
	        {
	            driver.quit();
	        }
	    }


}
