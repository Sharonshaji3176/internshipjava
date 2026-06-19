package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Framehandling extends Base {
	public void framehandling() {//frame webpage embedded in webpage.selinium-switchto-frame-interact it
		
		driver.navigate().to("https://demo.guru99.com/test/guru99home/");
		WebElement frame = driver.findElement(By.xpath("//frame[@id='a077aa5e']"));
		driver.switchTo().frame(frame);
	    WebElement ad = driver.findElement(By.xpath("//img[@src='Jmeter720.png'"));
	    ad.click();
	}

	public static void main(String[] args) {
		Framehandling fr = new Framehandling();
		fr.browserinitialation();
		fr.framehandling();// TODO Auto-generated method stub

	}

}
