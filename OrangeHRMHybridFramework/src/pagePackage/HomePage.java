package pagePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	@FindBy(xpath="//a[contains(@href,'viewAdmin')]")private WebElement adminLink;
	@FindBy(xpath="//a[contains(@href,'Pim')]")private WebElement pimLink;
	@FindBy(xpath="//a[contains(@href,'Lea')]")private WebElement leaveLink;
	@FindBy(xpath="//a[contains(@href,'Tim')]")private WebElement timeLink;
	@FindBy(xpath="//a[contains(@href,'recr')]")private WebElement recruitmentLink;
	@FindBy(xpath="//a[contains(@href,'Det')]")private WebElement MyInfoLink;
	@FindBy(xpath="//a[contains(@href,'perf')]")private WebElement performanceLink;
	@FindBy(xpath="//a[contains(@href,'dash')]")private WebElement dashboardLink;
	@FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")private WebElement downiconLogout;
	@FindBy(xpath="//a[contains(@href,'log')]")private WebElement logoutLink;
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}


	public WebElement getAdminLink() {
		return adminLink;
	}


	public WebElement getPimLink() {
		return pimLink;
	}


	public WebElement getLeaveLink() {
		return leaveLink;
	}


	public WebElement getTimeLink() {
		return timeLink;
	}


	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}


	public WebElement getMyInfoLink() {
		return MyInfoLink;
	}


	public WebElement getPerformanceLink() {
		return performanceLink;
	}


	public WebElement getDashboardLink() {
		return dashboardLink;
	}


	public WebElement getDowniconLogout() {
		return downiconLogout;
	}


	public WebElement getLogoutLink() {
		return logoutLink;
	}
	
	public void clickAdmin()
	{
		adminLink.click();
	}
	
	public void clickPIM()
	{
		pimLink.click();
	}
	
	public void clickLeave()
	{
		leaveLink.click();
	}
	
	public void clickTime()
	{
		timeLink.click();
	}
	
	public void clickRecruitment()
	{
		recruitmentLink.click();
	}
	
	public void clickMyInfo()
	{
		MyInfoLink.click();
	}
	
	public void clickPerformance()
	{
		performanceLink.click();
	}
	
	
	public void clickDashboard()
	{
		dashboardLink.click();
	}
	
	
	public void logout() throws InterruptedException
	{
		downiconLogout.click();
		Thread.sleep(1000);
		logoutLink.click();
	}
	
}
