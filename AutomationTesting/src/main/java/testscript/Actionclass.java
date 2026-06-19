package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Actionclass  extends Base {
	public void draganddrop() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragfrom = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		WebElement dragto = driver.findElement(By.xpath("//div[@id='mydropzone']"));
		//syntax Ations objectname = new Actions(WebDriver reference variable);
		Actions action = new Actions(driver);
		action.dragAndDrop(dragfrom, dragto).perform();
	}
	public void rightclick() {
		//contextClick()
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragfrom = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action = new Actions(driver);
		action.contextClick(dragfrom).perform();
	}
	public void mouseover() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragfrom = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action = new Actions(driver);
		action.moveToElement(dragfrom).perform();
		
	}
	public void clickmethod() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragfrom = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action = new Actions(driver);
		action.click(dragfrom).perform();
		
	}
	public void doubleclickmethod() {
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");
		WebElement dragfrom = driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions action = new Actions(driver);
		action.doubleClick(dragfrom).perform();
		
		
	}

	public static void main(String[] args) {
		Actionclass  ac = new Actionclass ();
		ac.browserinitialation();
		ac.draganddrop();
		ac.rightclick();
		ac.mouseover();
		ac.clickmethod();
		ac.doubleclickmethod();// TODO Auto-generated method stub

	}

}
