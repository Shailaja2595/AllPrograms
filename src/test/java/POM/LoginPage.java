package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{
	
	    WebDriver driver;

	    

	    @FindBy(xpath="//input [@id='email']") private WebElement userid;
	    @FindBy(xpath="//input [@id='pass']") private WebElement userpass;
	    @FindBy(xpath="//button [@type='submit']") private WebElement userlogin;
	
	    
	    
	    
	    // Constructor
	    public LoginPage(WebDriver driver) 
	    {

	        PageFactory.initElements(driver, this);
	    }
    

	    // Actions
	    public void enterUsername(String user)
	    {
	    	
	    	userid.sendKeys(user);
	    }

	    public void enterPassword(String pass)
	    {
	    	userpass.sendKeys(pass);
	      
	    }

	    public void clickLogin()
	    {

	    	userlogin.sendKeys();
	        
	    }




}
