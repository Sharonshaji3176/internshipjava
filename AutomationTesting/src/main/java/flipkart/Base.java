package flipkart;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import flipkart.Base;
public class Base {
		public WebDriver driver;
		public void browserinitialation() {
			 driver= new ChromeDriver();
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
			//driver.quit();
		}
		public void browserQuitAndClose()
		{
			//driver.close();
			driver.quit();
		}
	public static void main(String[] args) {
		Base obj = new Base();
	    obj.browserinitialation();
	    obj.browserQuitAndClose();
		// TODO Auto-generated method stub

	}

}
