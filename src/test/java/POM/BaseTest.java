package POM;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;


public class BaseTest
{

	    public WebDriver driver;

	    @BeforeMethod
	    public void setup() throws IOException 
	    {
	        driver = new ChromeDriver();
	        
	        FileInputStream fs=new FileInputStream("./src/test/java/POM/testdata.properties");
	    	Properties p=new Properties();
	    	p.load(fs);
	    	
	    	String url1 = p.getProperty("url");
	        driver.get(url1);
	    }

	    @AfterMethod
	    public void tearDown() 
	    {
	    
	    	driver.quit();
	    }
	

	
}
