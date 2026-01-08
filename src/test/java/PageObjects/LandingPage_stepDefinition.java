package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage_stepDefinition 
{
	public WebDriver driver;
   
	By search=By.xpath("//input[@type='search']");
	By productName=By.cssSelector("h4.product-name");
	By topDeals=By.linkText("Top Deals");
	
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
	public void selectTopDealsPage()
	{
		driver.findElement(topDeals).click();
	}
}
