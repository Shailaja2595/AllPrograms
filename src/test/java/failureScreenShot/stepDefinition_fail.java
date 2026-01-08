package failureScreenShot;

import java.sql.DriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;

public class stepDefinition_fail

{
	
	@Given("user is on the login page")
    public void user_is_on_login_page() 
	{

		FailTestCase_Utility.driver.get("https://example.com/login");
    }
}
