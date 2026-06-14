package SeleniumSessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UtiClass {
 private static WebDriver driver;
 
	public static void main(String[] args) {
		
      driver=new ChromeDriver();
      driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
      
//   //   1]Find Element + Perform Action (Click ,endKeys,getText,isDisplayed)
//      driver.findElement(By.id("input-email")).sendKeys("naveen@gmail.com");
//      driver.findElement(By.id("input-password")).sendKeys("naveen");
   //   2]
      
//    WebElement emailId=  driver.findElement(By.id("input-email"));
//    WebElement pass=driver.findElement(By.id("input-password"));
//    emailId.sendKeys("naveen@gmail.com");
//    emailId.sendKeys("Tom@gmail.com");
//    pass.sendKeys("naveen");
    
    //3rd Approach
    
//     By emailid=(By.id("input-email"));//No driver is involved in this
//     By password=(By.id("input-password"));
//     
//     WebElement e=  driver.findElement(emailid);
//     WebElement p=  driver.findElement(password);
//      
//  e.sendKeys("naveen@gmail.com");
//  p.sendKeys("Tom");
  
  //4th approach 
  By emailid=(By.id("input_emailid"));
  By pass=(By.id("input_password"));
  
  getElement(emailid);
  getElement(pass);
      
      
}
	
	public static  WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	

}