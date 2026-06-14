package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class UtilityClass {
	
	private WebDriver driver;
	public WebDriver initBrowser(String BrowserName)
	{
		System.out.println("Launch the browser" +BrowserName);
		switch (BrowserName.toLowerCase().trim()) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
			
            default:
            	System.out.println("Please enter the valid browser name : " + BrowserName);
            	throw new BrowserException("Invalid Browser");
	     
		
		
		}
		return driver;
	}
public void EnterUrl(String url)
{
	if(url == "Null")
	{
         throw new BrowserException("Null url value cannot accepted" +url );
	}
	if(url.indexOf("http") != 0)
	{
		throw new BrowserException("Please enter correct url" +url);
    }
           driver.get(url);
}

public String getPageTitle()
{
	String title=driver.getTitle();
	System.out.println("The title of the application" +title);
	return title;
}
public String getCurrenturl()
{
	String currentUrl=driver.getCurrentUrl();
	System.out.println(currentUrl);
	return currentUrl;
	
}
public void CloseBrowser()
{
  	driver.close();
}

public void ElementFind() {
	
	//1st way to find out elements
	//driver.findElement(By.id("user_login")).sendKeys("naveen@gmail.com");
	//driver.findElement(By.id("user_pass")).sendKeys("Naveen");
	
	
	
	//2nd way to find element
//	By emailid=(By.id("user_login"));
//	WebElement d=driver.findElement(emailid);
//	d.sendKeys("naveen@gmail.com");
//	
//	By pass=(By.id("user_pass"));
//	WebElement d1=driver.findElement(pass);
//	d1.sendKeys("naveen");
	
	//3rd way to find out  element
	WebElement f=driver.findElement(By.id("user_login"));
	f.sendKeys("naveen@gmail.com");
	
	WebElement g=driver.findElement(By.id("user_pass"));
	g.sendKeys("Neelam");
//	WebElement f1=driver.findElement(By.id("user_pass"));
//	f1.sendKeys("naveen");
//	
}




}