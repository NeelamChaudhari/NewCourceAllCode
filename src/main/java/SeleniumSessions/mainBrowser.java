package SeleniumSessions;

public class mainBrowser {
	public static void main(String[] args) {
		BrowserUtil brUtil=new BrowserUtil();
		brUtil.initBrowser("chrome");
		brUtil.enterUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
	}


}
