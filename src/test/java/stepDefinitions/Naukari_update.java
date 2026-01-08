package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import POM.Naukari_POM;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Naukari_update 
{
	    WebDriver driver;
	   
	 Naukari_POM v;
		FileInputStream f;
		Properties p;
		
	    @Given("the user launches the browser and navigates to Naukri website")
	    public void launch_naukri_website() throws IOException, InterruptedException 
	    {
	    	driver = new ChromeDriver(); 

			f = new FileInputStream("./src/test/java/POM/Naukari.properties");

			p = new Properties();
			p.load(f);
			
			String url = p.getProperty("QA");
		
			driver.get(url);
			Thread.sleep(3000);
			v = new Naukari_POM(driver);

	    }

	    @When("the user clicks on the Login button")
	    public void click_login_button()
	    {
	    	v = new Naukari_POM(driver);
	       v.clickLogin1();
	    }

	    @When("the user enters valid credentials")
	    public void enter_credentials(DataTable dataTable) throws InterruptedException 
	    {
	    
	    	String username = p.getProperty("email");
	    	Thread.sleep(3000);
	    	v.enterUsername(username);
	    	
	    	String password = p.getProperty("password");
	    	
	    	v.enterPassword(password);
	    	
	    }

	    @When("the user clicks on the Submit button")
	    public void click_submit_button() throws InterruptedException
	    {
	       v.clickLogin2();
	       Thread.sleep(3000);
	    }


	    @When("the user navigates to the \"View & Update Profile\" section")
	    public void navigate_to_update_profile() throws InterruptedException {
	    	Thread.sleep(3000);
	        v.view_update();
	        
	    }

//	    @When("the user uploads the updated resume file")
//	    public void upload_resume() {
//	        WebElement uploadBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
//	            By.xpath("//input[@type='file' and @id='attachCV']")));
//	        uploadBtn.sendKeys("C:\\Users\\YourUser\\Documents\\resume_updated.pdf");
//	    }
//
//	    @Then("the resume should be uploaded successfully")
//	    public void verify_resume_upload() {
//	        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
//	            By.xpath("//*[contains(text(),'Resume Uploaded')]")));
//	        Assert.assertTrue(successMsg.isDisplayed());
//	    }
	

	
}
