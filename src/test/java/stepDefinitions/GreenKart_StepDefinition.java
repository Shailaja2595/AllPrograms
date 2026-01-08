package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GreenKart_StepDefinition 
{
    public WebDriver driver;
    public String landingPageProductName ;
    public String offerPageProductName;
    
         @Given("user is on GreenCart page")
         public void user_is_on_green_cart_page() 
          {
//              driver=new ChromeDriver();
//              driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        	 System.out.println("hi given");
          }
         
         
         @When("user searched with Shortname {string} and extract actucal name of product")
         public void user_searched_with_shortname_and_extract_actucal_name_of_product(String shortName) throws InterruptedException
          {
        	 driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
        	 Thread.sleep(2000);
         landingPageProductName = driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
	       System.out.println(landingPageProductName+"is extracted from HomePage");
          }
         
	
	@Then("user searched for {string} Shortname in offers page")
	public void user_searched_for_shortname_in_offers_page(String shortName) throws InterruptedException 
	{
		 driver.findElement(By.linkText("Top Deals")).click();
    	 
     	Set<String> s1 = driver.getWindowHandles();
     	
     	
     	for (String s : s1) {
			
     		System.out.println(s);
     		
		}
     	
         Iterator<String> i1 = s1.iterator();
         String parentwindow = i1.next();
         String childwindow = i1.next();
         driver.switchTo().window(childwindow);
         
    	 driver.findElement(By.xpath("//input[@type='search']")).sendKeys(shortName);
    	 Thread.sleep(2000);
    	 
     offerPageProductName = driver.findElement(By.partialLinkText("Tomato")).getText();
	}
	
	
	@Then("validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page()
	{
		Assert.assertEquals(offerPageProductName, landingPageProductName);
	}
	
	
	
	
	
	
	
}
