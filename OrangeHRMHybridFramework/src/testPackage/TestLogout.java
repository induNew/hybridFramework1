package testPackage;

import java.io.IOException;

import generic.BaseTest;
import generic.Flib;
import generic.WebDriverCommonLib;
import pagePackage.HomePage;
import pagePackage.LoginPage;

public class TestLogout extends BaseTest {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		BaseTest bt = new BaseTest();
		bt.setUp();
		LoginPage lp = new LoginPage(driver);
		Flib flib = new Flib();
		Thread.sleep(4000);
		lp.validLogin(flib.readPropertyFile(PROP_PATH,"username"),flib.readPropertyFile(PROP_PATH,"password") );
	
		
		HomePage hp = new HomePage(driver);
		hp.logout();
		Thread.sleep(5000);
		WebDriverCommonLib wb = new WebDriverCommonLib();
		wb.takeScreenshotOfTheWebPage("ss1");
	}

}
