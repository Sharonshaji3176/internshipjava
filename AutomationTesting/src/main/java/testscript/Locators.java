package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class Locators extends Base {

		public void id() {
			driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
			//WebElement ElementName = driver.findElement(By.locator("locatorvalue"));
			WebElement input = driver.findElement(By.id("single-input-field"));
			input.sendKeys("Hello");
			WebElement showmessage = driver.findElement(By.id("button-one"));
			showmessage.click();
			}
	

	public static void main(String[] args) {
		Locators obj = new Locators();
		obj.browserinitialation();
		obj.id();
		// TODO Auto-generated method stub

	}

}
