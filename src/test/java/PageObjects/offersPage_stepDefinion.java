package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class offersPage_stepDefinion 
{
	public WebDriver driver;
	   
	By search=By.xpath("//input[@type='search']");
	By productName=(By.partialLinkText("Tomato"));
	
	public void searchItem(String name)
	{
		driver.findElement(search).sendKeys(name);
	}
	
	public void getSearchText()
	{
		driver.findElement(search).getText();
	}
	
	public String getproductName()
	{
		return driver.findElement(productName).getText();
	}
}
