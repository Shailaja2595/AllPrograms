package Hook_File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks

{
	public static WebDriver driver;

	@Before
	public void browserlunch() {

		driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();
	}

	@After
	public void tearDown() 
	{
		if(driver!=null)
		{
		driver.quit();
		}
	}

}
