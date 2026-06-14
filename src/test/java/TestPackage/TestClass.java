
package TestPackage;

import SeleniumSessions.UtilityClass;

public class TestClass {
public static void main(String[] args) throws InterruptedException {
	UtilityClass u=new UtilityClass();
	u.initBrowser("Chrome");
	u.EnterUrl("https://naveenautomationlabs.com/wp-login.php");
	Thread.sleep(2000);
	u.getPageTitle();
	u.getCurrenturl();
	//u.CloseBrowser();
	Thread.sleep(2000);
	u.ElementFind();
	Thread.sleep(5000);
	
}
}
