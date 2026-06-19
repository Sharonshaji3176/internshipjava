package testscript;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class Alerthandling extends Base {
public void simplealerts() {
	driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	WebElement simpleclick = driver.findElement(By.xpath("//button[@onclick='jsAlert()']"));
	simpleclick.click();
     Alert alert = driver.switchTo().alert();
	    alert.accept();   // Click OK
	}
public void confirmationalert() {
	driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	WebElement confirmClick = driver.findElement(By.xpath("//button[@onclick='jsConfirm()']"));
	confirmClick.click();
	 Alert alert = driver.switchTo().alert();
	 alert.accept(); 
}
public void promptalert() {
	driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
	WebElement promptClick = driver.findElement(By.xpath("//button[@onclick='jsPrompt()']"));
	promptClick.click();
	 Alert alert = driver.switchTo().alert();
	 alert.sendKeys("Sharon");
	 alert.accept(); 
}
	public static void main(String[] args) {
		Alerthandling ah = new  Alerthandling();
		ah.browserinitialation();
		ah.simplealerts();
		ah.confirmationalert();
		ah.promptalert();//TODO Auto-generated method stub

	}

}
