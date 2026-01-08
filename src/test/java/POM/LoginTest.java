package POM;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest
{


	    @Test
	    public void verifyValidLogin() throws IOException 
	    {
	    	
	    	FileInputStream fs=new FileInputStream("./src/test/java/POM/testdata.properties");
	    	Properties p=new Properties();
	    	p.load(fs);
	    	
	    	String username = p.getProperty("id");
	    	
	    	String pass = p.getProperty("pass");
	    	
	        LoginPage login = new LoginPage(driver);
	    
	        login.enterUsername(username);
	        login.enterPassword(pass);
	        login.clickLogin();
	        
	        // Verify title
	        String actualTitle = driver.getTitle();
	        System.out.println(actualTitle);
	        Assert.assertEquals(actualTitle, "Dashboard");
	    }
	


	
	
}
