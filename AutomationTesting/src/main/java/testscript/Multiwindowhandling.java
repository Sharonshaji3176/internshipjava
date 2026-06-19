package testscript;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Multiwindowhandling extends Base{
	public void  windowhandle() {
		driver.navigate().to("https://webdriveruniversity.com/");
		Actions act = new Actions(driver);
		WebElement contact = driver.findElement(By.xpath("//h1[text()='CONTACT US']"));
		//contact.click();
		act.click(contact).perform();
		WebElement login = driver.findElement(By.xpath("//h1[text()='LOGIN PORTAL']"));
		//login.click();
		act.click(login).perform();
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		System.out.println("*******************************************");
		Set<String> allwindows = driver.getWindowHandles();
		for(String temp:allwindows) {
			System.out.println(temp);
			driver.switchTo().window(temp);
			System.out.println(driver.getTitle());
			System.out.println(driver.getCurrentUrl());
			
			System.out.println("*******************************************");
		}
		}

	
	public static void main(String[] args) {
		Multiwindowhandling mu = new Multiwindowhandling();
		mu.browserinitialation();
		mu.windowhandle();// TODO Auto-generated method stub

	}

}


