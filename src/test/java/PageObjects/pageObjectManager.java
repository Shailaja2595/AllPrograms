package PageObjects;

import org.openqa.selenium.WebDriver;

public class pageObjectManager 
{
  public WebDriver driver;
  public offersPage_stepDefinion offerspage;
  public LandingPage_stepDefinition landingPage;
  
          public pageObjectManager(WebDriver driver)
          {
	            this.driver=driver;
          }
          
          public  LandingPage_stepDefinition getLandingPage()
          {
        	  landingPage=new LandingPage_stepDefinition();
        	  return landingPage;
          }
          
          public offersPage_stepDefinion OffersPage()
          {
        	  offerspage=new offersPage_stepDefinion();
        	  return offerspage;
          }
          
          
}
