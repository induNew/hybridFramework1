package testPackage;

import java.io.IOException;

import generic.BaseTest;
import generic.Flib;
import pagePackage.LoginPage;

public class TestValidLogin extends BaseTest{


	public static void main(String[] args) throws IOException, InterruptedException {

		BaseTest bt = new BaseTest();
		bt.setUp();
		LoginPage lp = new LoginPage(driver);
		Flib flib = new Flib();
		Thread.sleep(4000);
		lp.validLogin(flib.readPropertyFile(PROP_PATH,"username"),flib.readPropertyFile(PROP_PATH,"password") );
		bt.tearDown();
	}

}
