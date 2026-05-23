package pageobjectmodal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[1]/a")
	WebElement Admin;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[2]/a")
	WebElement PIM;
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[3]/a")
	WebElement leave;

	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[4]/a")
	WebElement time;
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[5]/a")
	WebElement Recruitment;
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[6]/a")
	WebElement myinfo;
	
	@FindBy(xpath = "//ul[@class='oxd-main-menu']/li[7]/a")
	WebElement Performance;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[8]/a")
	WebElement Dashboard;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[9]/a")
	WebElement Directory;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[10]/a")
	WebElement Maintence;
	
	@FindBy(xpath = "//button[text()=' Cancel ']")
	WebElement cancelbtn;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[11]/a")
	WebElement claim;
	
	@FindBy(xpath="//ul[@class='oxd-main-menu']/li[12]/a")
	WebElement buzz;
	
	public void clickadmin()
	{
		Admin.click();
	
	}
	
	public void clickPIM()
	{
		PIM.click();
	}
	
	public void clickleave()
	{
		leave.click();
	}
	
	public void clicktime()
	{
		time.click();
	}
	
	public void clickrecruitment()
	{
		Recruitment.click();
	}
	
	public void clickmyinfo()
	{
		myinfo.click();
	}
	
	public void clickPerformance()
	{
		Performance.click();
	}
	
	public void clickDashboard()
	{
		Dashboard.click();
	}
	
	public void clickDirectory()
	{
		Directory.click();
	}
	
	public void ClickMaintence()
	{
		Maintence.click();
	}
	
	public void clickcancelbtn()
	{
		cancelbtn.click();
	}
	
	public void clickclaim()
	{
		claim.click();
	}
	
	public void clickbuzz()
	{
		buzz.click();
	}
	
}
