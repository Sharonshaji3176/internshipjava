package testscript;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Radiobuttonhandling  extends Base{
	public void radiohandling() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement male = driver.findElement(By.xpath("//input[@id='inlineRadio1']"));
		male.click();
		
		WebElement button = driver.findElement(By.xpath("//button[@id='button-one']"));
		button.click();
	}
	public void radiohandleing2() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement male = driver.findElement(By.xpath("//input[@id='inlineRadio1']"));
		if(male.isSelected()) {
			System.out.println("Already selected");	
		}
		else {
			//System.out.println("Not selected");
			male.click();		}
	}
	public static void main(String[] args) {
		Radiobuttonhandling obj = new Radiobuttonhandling();
		obj.browserinitialation();
		//obj.radiohandling();
		obj.radiohandleing2();// TODO Auto-generated method stub

	}



	

}