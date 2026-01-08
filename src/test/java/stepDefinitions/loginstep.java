package stepDefinitions;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import xcv.loginlandingpage;

public class loginstep{
	
	WebDriver driver;
	
	 loginlandingpage lf;

	
	public loginstep() {
        this.driver = hooks.driver;//  Correct reference to Hooks class
        this.lf = new loginlandingpage(driver);  //  Initialize page object once

    }
	
	@Given("the user launches the browser and opens the naukari site")
	public void the_user_launches_the_browser_and_opens_the_naukari_site() throws InterruptedException {
       System.out.println("its open site");  
       lf.clickLogin1();
       
     Thread.sleep(3000);
	}
	@When("user should be enter with {string} and pass {string}")
	public void user_should_be_enter_with_and_pass(String string, String string2) {
		
		lf.enterUsername(string);
		lf.enterPassword(string2);
	   
	}
	@When("the user clicks the Submit button")
	public void the_user_clicks_the_submit_button() throws InterruptedException {
	 lf.clickLogin2();
	 Thread.sleep(3000);
	}
	@Then("naukari home page should be open")
	public void naukari_home_page_should_be_open() {
	  
	}
	
	@Then("user should be logout")
	public void user_should_be_logout() throws InterruptedException {
	    lf.clickprofile();
	    Thread.sleep(2000);
	    lf.clicklogout();
	    Thread.sleep(2000);
	    System.out.println("logout succefully");
	}
}
