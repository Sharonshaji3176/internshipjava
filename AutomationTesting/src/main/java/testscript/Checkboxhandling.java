package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Checkboxhandling extends Base{
	public void checkboxhandling() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement click = driver.findElement(By.xpath("//input[@id='gridCheck']"));
		click.click();
		if (click.isSelected()) {
			System.out.println("Single Checkbox passed");
		}else {
			System.out.println("failed");
		}
		
	}

	public static void main(String[] args) {
		Checkboxhandling obj = new Checkboxhandling();
		obj.browserinitialation();
		obj.checkboxhandling();
		
					}
			}
			
