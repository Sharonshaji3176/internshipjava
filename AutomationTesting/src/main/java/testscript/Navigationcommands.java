package testscript;

public class Navigationcommands extends Base {
	public void navigationCommand() {
		driver.navigate().to("https://www.flipkart.com/");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}

	public static void main(String[] args) {
		Navigationcommands nc = new Navigationcommands();
		nc.browserinitialation();
		nc.navigationCommand();
		nc.browserQuitAndClose();// TODO Auto-generated method stub

	}

}
