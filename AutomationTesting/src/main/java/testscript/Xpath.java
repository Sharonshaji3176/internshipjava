package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/*absolute Xpath
 * 1. starts from the route node(html)
 * 2. shows the complete path from the begining to the element
 * 3. begins with single slash
 * eg : /html/body/section/div/div/div[2]/div[2]/div/div[2]/form/div[1]/input
 * 
 * Disadvantages :
 * 1. very long
 * 2. break easily if page structure changes
 * 
 * Relative Xpath
 * 1. starts from anywhere in the dom
 * 2. begins with double slash
 * 3. more flexible and commonly used in automation
 * 
 * Advantages :
 * 1. short
 * 2. stable
 * 3. mostly used in automation
 */

public class Xpath extends Base {


	public void relativexpath() {
	WebElement	showmessage = driver.findElement(By.xpath("//button[@id='button-one']"));
		}
	public void text() {
		//Syntax - //tagname[text()='value'];
		WebElement show = driver.findElement(By.xpath("//button[text()='Show Message']"));
	}

			public static void main(String[] args) {
				// TODO Auto-generated method stub

			}

			// TODO Auto-generated method stub

	}


