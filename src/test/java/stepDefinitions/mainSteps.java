package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class mainSteps {
	
	@Given("user  is on netbanking landing page")
	public void user_is_on_netbanking_landing_page() 
	{
	   System.out.println("user landed on netbanking  page");
	}
	
	@Given("user is on practice landing page")
	public void user_is_on_practice_landing_page()
	{
	    System.out.println("user is on practice landing page");
	    Assert.assertTrue(false);
	}

	@When("user signup into application")
	public void user_signup_into_application(List <String> data) 
	{
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2)
				);
		System.out.println(data.get(3));
		
		System.out.println("user signup into application");
	  
	}
	
	@When("user  login application with {string} and {string}")
	public void user_login_application_with_and(String username, String password)
	{
		System.out.println(username+"and password is"+password);
	}

	
	
//	@When("^user login into application with (.+) and (.+) $")
//	public void user_login_into_application_with_password(String username , String password) 
//	{
//		
//		
//		System.out.println(username+"and password is"+password);
//	  
//	}


	@Then("HomePage is displayed")
	public void home_page_is_displayed()
	{
         System.out.println("HomePage is displayed");
	}

	@And("cards are display")
	public void cards_are_display() 
	{
		System.out.println("cards are display");
		
	}
//	@Given("setup the entries in database")
//	public void setupEntries()
//	{
//		System.out.println("******************");
//		System.out.println("setup the entries in database");
//	}
	
//	@When(" hit the home page url of banking site")
//	public void hitUrl()
//	{
//		System.out.println(" hit the home page url of banking site");
//	}
	
	
	@Given("setup  the entries in database")
	public void setup_the_entries_in_database()
	{

		System.out.println("******************");
		System.out.println("setup the entries in database");
		
	}
	@When("launch the browser from config variables")
	public void launch_the_browser_from_config_variables()
	{
		System.out.println("launch the browser from config variables");
	   
	}
	@When("hit the home page url of banking site")
	public void hit_the_home_page_url_of_banking_site() 
	{
		System.out.println(" hit the home page url of banking site");
	}
	
	
	
	
	
	
	
	
}
