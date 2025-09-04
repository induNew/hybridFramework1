package pagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewLeaveListPage {
	
	
	//declaration
	@FindBy(linkText ="Apply")private WebElement ApplyOption;
	@FindBy(linkText ="My Leave")private WebElement myLeaveOption;

	
	
	//initialization
	
	public ViewLeaveListPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}


	
	public void clickApply()
	{
		ApplyOption.click();
	}
	

	//utilization
	
	public WebElement getApplyOption() {
		return ApplyOption;
	}



	public WebElement getMyLeaveOption() {
		return myLeaveOption;
	}
	
	
	
	


	
}
