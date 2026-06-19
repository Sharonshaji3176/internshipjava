package flipkart;
import flipkart.Base;
import flipkart.BrowserCommands;

public class BrowserCommands extends Base{
	public void browsercommandsmethod() {
	String	title = driver.getTitle();
	System.out.println("Title");
    String url = driver.getCurrentUrl();
	System.out.println(url);
	String pagesource = driver.getPageSource();
	System.out.println(pagesource);
	}

	public static void main(String[] args) {
		BrowserCommands bc = new BrowserCommands();
		bc.browserinitialation();// TODO Auto-generated method stub
        bc.browsercommandsmethod();
        bc.browserQuitAndClose();
	}

}
