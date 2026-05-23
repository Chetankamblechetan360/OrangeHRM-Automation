package pageobjectmodal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage  extends BasePage
{
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	@FindBy(name="username")
	WebElement textusername;
	
	@FindBy(name="password")
	WebElement textpassword;
	 
	 @FindBy(xpath = "//button[@type='submit']")
	 WebElement btnLogin;
	 
	 public void enterUsername(String uname)
	 {
		 textusername.sendKeys(uname);
	 }

	 public void enterPassword(String pwd) 
	 {
		 textpassword.sendKeys(pwd);
	 }

	 public void clickLogin()
	 {
	        btnLogin.click();
	         
	 }
}