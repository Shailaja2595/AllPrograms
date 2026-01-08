package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Automation_project_Pom {
	public static WebDriver driver;

	@FindBy(id = "name")
	private WebElement name;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(id = "phone")
	private WebElement phone;
	
	@FindBy(id = "textarea")
	private WebElement address;
	
	@FindBy(xpath = "(//button[text()='Submit'])[1]")
	private WebElement submit;

	@FindBy(id = "draggable")
	private WebElement drag;
	
	@FindBy(id = "droppable")
	private WebElement drop;

	@FindBy(id = "country")
	private WebElement dropDown;

	public Automation_project_Pom(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void enterName(String name1) {
		name.sendKeys(name1);

	}

	public void enterEmail(String email1) {
		email.sendKeys(email1);
	}

	public void enterPhone(String phone1) {
		phone.sendKeys(phone1);

	}

	public void enterAddress(String address1) {
		address.sendKeys(address1);

	}

	public void submit() {
		submit.click();

	}


	public void drag_drop(WebDriver driver )
	{
	if(driver==null)
	{
		throw new IllegalStateException(" Driver is null in POM . Check Hooks and constructor.");
	}
	 this.driver = driver;
	    PageFactory.initElements(driver, this);
		Actions act = new Actions(driver);
	act.clickAndHold(drag).moveToElement(drop).build().perform();
	}

	
	public void dropDown() 
	{
		if(driver==null)
		{
			throw new IllegalStateException(" Driver is null in POM . Check Hooks and constructor.");
		}
		
	     this.driver = driver;
	      PageFactory.initElements(driver, this);
		    
		Select select = new Select(dropDown);
	   select.selectByVisibleText("Japan");
		
	}
}
