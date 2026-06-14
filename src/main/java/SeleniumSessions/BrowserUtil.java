package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {
	
	 static WebDriver driver;
	public WebDriver initBrowser(String BrowserName)
	{
		
	System.out.println("Enter the valid browser :" +BrowserName);
	switch (BrowserName.toLowerCase().trim())	{
	case "chrome":
		driver=new ChromeDriver();
		break;
	case "edge":
		driver=new EdgeDriver();
		break;
	case "firefox":
		driver=new FirefoxDriver();
		break;
	
	default:
		
	System.out.println("Please enter the valid browser :" +BrowserName);
		throw new BrowserException("Invalid browser");
	}
return driver;
}
	
public void enterUrl(String url)	
{
	if(url == "Null")
	{
		throw new BrowserException("url should not be null" +url);
	}
	if(url.indexOf("https")!=0)
	{
		throw new BrowserException("please enter the valid url" +url);	
	}
	driver.get(url);
	
}
	

//By emailId=(By.id("input_emailId"));
//
//By pass=(By.id("input_password"));
//
//
//elementUtil eleUtil=new elementUtil(driver);
//
//
//
//public static void doSendKeys(By locator,String value)
//{
//	getElement(locator).sendKeys(value);
//}
//
//public static WebElement getElement(By locator)
//{
//	return driver.findElement(locator);
//	
//}

	
	public void closeBrowser()
	{
		driver.quit();
	}
	
}
