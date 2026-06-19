package testscript;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	public WebDriver driver;
	public void browserinitialation() {
		 driver= new ChromeDriver();
		driver.get("https://selenium.qabible.in/");
		driver.manage().window().maximize();
		//driver.quit();
	}
	public void browserQuitAndClose()
	{
		//driver.close();
		driver.quit();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Base obj = new Base();
    obj.browserinitialation();
    obj.browserQuitAndClose();
	}

}
