package flipkart;

public class Navigation extends Base{
	public void navigationCommand() {
		driver.navigate().to("https://selenium.qabible.in/");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
