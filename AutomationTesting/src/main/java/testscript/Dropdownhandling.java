package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


public class Dropdownhandling extends Base{
		public void visibletext() {
			// syntax - Select objectname = new Select(webelement name);
			driver.navigate().to("https://selenium.qabible.in/select-input.php");
			WebElement selectcolor = driver.findElement(By.xpath("//select[@id='single-input-field']"));
			Select select = new Select(selectcolor);
			select.selectByVisibleText("Red");
		}
		public void index() {
			driver.navigate().to("https://selenium.qabible.in/select-input.php");
			WebElement selectcolor = driver.findElement(By.xpath("//select[@id='single-input-field']"));
			Select select = new Select(selectcolor);
			select.selectByIndex(2);
		}
		public void value() {
			driver.navigate().to("https://selenium.qabible.in/select-input.php");
			WebElement selectcolor = driver.findElement(By.xpath("//select[@id='single-input-field']"));
			Select select = new Select(selectcolor);
			select.selectByValue("Green");
		}

		
	public static void main(String[] args) {
		Dropdownhandling obj = new Dropdownhandling();
		obj.browserinitialation();
		//obj.visibletext();
		//obj.index();
		obj.value();
		// TODO Auto-generated method stub
// TODO Auto-generated method stub

	}

}


