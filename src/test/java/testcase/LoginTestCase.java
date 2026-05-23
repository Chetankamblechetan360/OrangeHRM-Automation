package testcase;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import listeners.ExtentListener;
import pageobjectmodal.HomePage;
import pageobjectmodal.LoginPage;
import pageobjectmodal.LogoutPage;
import utilities.CaptureScreen;

public class LoginTestCase extends BaseClass 
{     
    @Test
    public void testCaseLogin() throws IOException
    {   
        ExtentListener.test.info("Login Test Started");

        LoginPage lp = new LoginPage(driver);

        ExtentListener.test.info("Entering Username");
        lp.enterUsername(Pro.getProperty("username"));

        ExtentListener.test.info("Entering Password");
        lp.enterPassword(Pro.getProperty("password"));

        CaptureScreen.captureScreenshot(driver, "BeforeLogin");

        ExtentListener.test.info("Clicking Login Button");
        lp.clickLogin();

        CaptureScreen.captureScreenshot(driver, "AfterLogin");

        HomePage hp = new HomePage(driver);

        // Validation
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("OrangeHRM"));

        ExtentListener.test.pass("Login Successful");

        // Navigation
        hp.clickadmin();
        hp.clickPIM();
        hp.clickleave();
        hp.clicktime();
        hp.clickrecruitment();
        hp.clickmyinfo();
        hp.clickPerformance();
        hp.clickDashboard();
        hp.clickDirectory();
        hp.ClickMaintence();
        hp.clickcancelbtn();
        hp.clickclaim();
        hp.clickbuzz();

        // Logout Actions
        LogoutPage lo = new LogoutPage(driver);

        lo.clicklogoutusr();
        lo.clickabout();
        lo.clickx();

        lo.clickSupport();

        lo.clicklogoutusr1();
        lo.clickChangePassword();

        lo.clicklogoutusr2();
        lo.clicklogout();

        ExtentListener.test.pass("Logout Successful");
    }
}