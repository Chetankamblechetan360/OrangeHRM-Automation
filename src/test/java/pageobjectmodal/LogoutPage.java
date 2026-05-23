package pageobjectmodal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPage  extends BasePage
{
	public LogoutPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//p[text()='John Conner']")
	WebElement logoutusr;
	
	@FindBy(xpath = "//a[text()='About']")
	WebElement About;
	
	@FindBy(xpath = "//button[text()='×']")
	WebElement x;
	
	@FindBy(xpath = "//a[text()='Support']")
	WebElement Support;
	
	@FindBy(xpath = "//p[text()='John Conner']")
	WebElement logoutusr1;
	
	
	@FindBy(xpath = "//a[text()='Change Password']")
	WebElement ChangePassword;
	
	@FindBy(xpath = "//p[text()='John Conner']")
	WebElement logoutusr2;
	
	@FindBy(xpath = "//a[text()='Logout']")
	WebElement logout;
	
	
	
	public void clicklogoutusr()
	{
		logoutusr.click();
		
	}
	
	public void clickabout()
	{
           About.click();
	}
	
	public void clickx()
	{
		x.click();
	}
	public void clickSupport()
	{
		Support.click();
	}
	
    public void clicklogoutusr1()
    {
    	logoutusr1.click();
    }
	
	public void clickChangePassword()
	{
		ChangePassword.click();
	}
	
	 public void clicklogoutusr2()
	 {
		 logoutusr2.click();
	 }
	 
	public void clicklogout()
	{
		logout.click();
	}
}
