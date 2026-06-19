package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class Click extends Base {
	public void clickab() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement clicka = driver.findElement(By.xpath("//input[@id='value-a']"));
		clicka.sendKeys("10");
		WebElement clickb = driver.findElement(By.xpath("//input[@id='value-b']"));
		clickb.sendKeys("25");
		WebElement showmessage = driver.findElement(By.xpath("//button[@id='button-two']"));
		showmessage.click();
	}
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Click obj = new Click();
		obj.browserinitialation();
		obj.clickab();
		// TODO Auto-generated method stub

		
			

			
	}

}
