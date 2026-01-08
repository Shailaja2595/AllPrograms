package POM;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Naukari_POM
{

	WebDriver driver;

    @FindBy(xpath="//a[@id='login_Layer']") private WebElement first_login;
    @FindBy(xpath="(//input[@type='text'])[1]") private WebElement email;
    @FindBy(xpath="(//input[@type='password'])[1]") private WebElement password;
    @FindBy(xpath="//button[text()='Login']") private WebElement second_login;
    
    @FindBy(xpath="//img[@alt='naukri user profile img']") private WebElement view_image;
    @FindBy(xpath="//a[text()='View & Update Profile']") private WebElement view_update_profile;
  

    // Constructor
    public Naukari_POM(WebDriver driver) 
    {

        PageFactory.initElements(driver, this);
    }

    // Actions
    
    public void clickLogin1()
    {

    	first_login.click();;
        
    }
   
    public void enterUsername(String user)
    {
    	email.sendKeys(user);
    }

    public void enterPassword(String pass)
    {
    	password.sendKeys(pass);
      
    }

    public void clickLogin2()
    {

    	second_login.click();
    	
    }
    
    public void view_update() throws InterruptedException
    {
    	view_image.click();
    	Thread.sleep(2000);
    	view_update_profile.click();
    }

	
}
