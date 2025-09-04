package pagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


	//declaration
	@FindBy(name="username")private WebElement usn;
	@FindBy(name="password")private WebElement psw;
	@FindBy(xpath="//button[@type='submit']")private WebElement loginBtn;
	@FindBy(xpath="//p[contains(.,'Forgot')]")private WebElement forgetPswLink;
	@FindBy(linkText="OrangeHRM, Inc")private WebElement privacyPolicyLink;





	//initialization

	public  LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}


	//utilization
	public WebElement getUsn() {
		return usn;
	}

	public WebElement getPsw() {
		return psw;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getForgetPswLink() {
		return forgetPswLink;
	}

	public WebElement getPrivacyPolicyLink() {
		return privacyPolicyLink;
	}
	
	
	public void sendUsername(String username)
	{
		usn.sendKeys(username);
	}
	
	public void sendPassword(String password)
	{
		psw.sendKeys(password);
	}
	
	public void clickLoginBtn()
	{
		loginBtn.click();
	}
	
	public void clickPrivacyPolicy()
	{
		privacyPolicyLink.click();
	}
	
	public void clickForgetPassword()
	{
		forgetPswLink.click();
	}
	
	
	//business logic methods
	
	public void validLogin(String validUsername,String validPassword) throws InterruptedException
	{
		usn.sendKeys(validUsername);
		psw.sendKeys(validPassword);
		loginBtn.click();
		Thread.sleep(1000);
		
	}
	
	public void invalidLogin(String invalidUsername,String invalidPassword) throws InterruptedException
	{
		usn.sendKeys(invalidUsername);
		psw.sendKeys(invalidPassword);
		loginBtn.click();
		Thread.sleep(1000);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

	

}
