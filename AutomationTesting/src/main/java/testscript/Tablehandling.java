package testscript;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class Tablehandling extends Base {
	public void table() {
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement tableone = driver.findElement(By.xpath("//table[@id='dtBasicExample']"));
		System.out.println(tableone.getText());
		
	
	}
	public void printrow() {
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement rowone = driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[1]"));
		System.out.println(rowone.getText());
		
	}
	public void printcell() {
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement cellone = driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[1]/td[1]"));
		System.out.println(cellone.getText());
	}
	public void printcolumn() {
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		List<WebElement> columnone = driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[1]"));
		for(WebElement col:columnone) {
			System.out.println(col.getText());
		}
	}

	public static void main(String[] args) {
		Tablehandling tb = new Tablehandling();
		tb.browserinitialation();
		tb.table();
		tb.printrow();
		tb.printcell();
		tb.printcolumn();// TODO Auto-generated method stub

	}

}
