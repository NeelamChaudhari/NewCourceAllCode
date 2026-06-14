package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTest {
	
	public static void main(String[] args) throws InterruptedException {
		BrowserUtil  brUtil=new BrowserUtil();
		WebDriver driver=brUtil.initBrowser("chrome");
		brUtil.enterUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		 By emailId=(By.id("input-email"));

		    By pass=(By.id("input-password"));


		elementUtil eleUtil=new elementUtil(driver);    
		eleUtil.doSendKeys(emailId, "neelam@gmail.com");
		eleUtil.doSendKeys(pass, "neelam");
		
		Thread.sleep(5000);
		brUtil.closeBrowser();
		
	}
	
	
	
	

}
