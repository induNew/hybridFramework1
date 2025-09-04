package testPackage;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import generic.BaseTest;
import generic.Flib;
import pagePackage.LoginPage;

public class TestInvalidLogin extends BaseTest {

	public static void main(String[] args) throws IOException, EncryptedDocumentException, InterruptedException {


		BaseTest bt = new BaseTest();
		bt.setUp();
		LoginPage lp = new LoginPage(driver);

		Flib flib = new Flib();
		int rowCount = flib.getLastRowNum(EXCEL_PATH,SHEET_NAME_INVALID_CREDS);


		for(int i=1;i<=rowCount;i++)
		{
			Thread.sleep(1000);
			lp.invalidLogin(flib.readExcelData(EXCEL_PATH, SHEET_NAME_INVALID_CREDS, i, 0), flib.readExcelData(EXCEL_PATH, SHEET_NAME_INVALID_CREDS, i, 1));
			Thread.sleep(1000);
		}

	}

}
