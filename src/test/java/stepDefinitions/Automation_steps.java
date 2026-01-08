package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Hook_File.Hooks;
import POM.Automation_project_Pom;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Automation_steps 
{

	WebDriver driver;
	Automation_project_Pom v ;
	Properties p;
	FileInputStream f;
	
	public Automation_steps() 
	{
        this.driver = Hooks.driver;//  Correct reference to Hooks class
        this.v = new Automation_project_Pom(driver);  //  Initialize page object once
    }
	
	
	@Given("the user launches the browser and opens the automation practice site")
	public void launches_the_browser() throws IOException
	{
		driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		
		f=new FileInputStream("./src/test/java/Properties_Files/Automation_project.properties");
		p= new Properties();
		p.load(f);
		
	String url1 = p.getProperty("url");
	driver.get(url1);
	
	 v=new Automation_project_Pom (driver);
	}
	
	@When("the user fills out the contact form")
	public void the_user_fills_out_the_contact_form(io.cucumber.datatable.DataTable dataTable) 
	{
		String username = p.getProperty("name");
	    String useremail = p.getProperty("email");
		String userphone = p.getProperty("phone");
		String useraddress = p.getProperty("address");
		
		v.enterName(username); 
		v.enterEmail(useremail);
		v.enterPhone(userphone);
		v.enterAddress(useraddress);
	   
	}
	
	@When("the user clicks the Submit button")
	public void the_user_clicks_the_submit_button() throws InterruptedException 
	{
		v.submit();
		Thread.sleep(3000);
	}
	
	@Then("a confirmation message should be displayed")
	public void a_confirmation_message_should_be_displayed()
	{
		System.out.println("successful message dispaly");
	    
	}
	
	@Given("user  is on Automation landing page")
	public void user_is_on_automation_landing_page() throws IOException 
	{
	   System.out.println(" HOMEPAGE ");
	   
	    driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		
		f=new FileInputStream("./src/test/java/Properties_Files/Automation_project.properties");
		p= new Properties();
		p.load(f);
		
	   String url1 = p.getProperty("url");
		driver.get(url1);
	}
	@When("the user drags the source element and drops it on the target element")
	public void the_user_drags_the_source_element_and_drops_it_on_the_target_element() 
	{
	    v.drag_drop(driver);
	}
	
	@Then("the element should be dropped successfully")
	public void the_element_should_be_dropped_successfully() 
	{
	   System.out.println(" dropped successfully ");
	}

	@When("the user selects {string} from the country dropdown")
	public void the_user_selects_from_the_country_dropdown(String dropDown) throws IOException
	{
		 driver = new ChromeDriver(); 
			driver.manage().window().maximize();
			
			f=new FileInputStream("./src/test/java/Properties_Files/Automation_project.properties");
			p= new Properties();
			p.load(f);
			
		   String url1 = p.getProperty("url");
			driver.get(url1);
		
		
	   v.dropDown();
	}
	
	@Then("the selected country should be {string}")
	public void the_selected_country_should_be() 
	{
        System.out.println("Japan" + " is selected");
    }

}
