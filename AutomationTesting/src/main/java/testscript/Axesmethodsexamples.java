package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Axesmethodsexamples extends Base {

		public void parent() {
			WebElement show = driver.findElement(By.xpath("//button[@id='button-one']//parent::form"));
		}
		public void child() {
			WebElement ul = driver.findElement(By.xpath("//div[@id='collapsibleNavbar']//child::ul"));
		}
		
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
