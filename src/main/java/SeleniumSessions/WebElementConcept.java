package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	static WebDriver driver;
	public static void main(String[] args) {
		
	 driver=new ChromeDriver();
	
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

    By emailId=(By.id("input-email"));

    By pass=(By.id("input-password"));


elementUtil eleUtil=new elementUtil(driver);    
eleUtil.doSendKeys(emailId, "neelam@gmail.com");
eleUtil.doSendKeys(pass, "neelam");

}
public static void doSendKeys(By locator,String value)
{
	getElement(locator).sendKeys(value);
}

public static WebElement getElement(By locator)
{
	return driver.findElement(locator);
	
}
	
	

}
