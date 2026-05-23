package testcase;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass
{
    WebDriver driver;
    Properties Pro;

    @BeforeClass
    @Parameters({"OS","browser"})
    public void setup(String os, String br) throws IOException
    {
        // Initialize Properties object
        Pro = new Properties();

        // Load config.properties file
        FileInputStream fs = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties");
        Pro.load(fs);

        // Launch browser
        if(br.equalsIgnoreCase("chrome"))
        {
        	driver = new ChromeDriver();
        }
        else if(br.equalsIgnoreCase("firefox"))
        {
           driver = new FirefoxDriver();
        }
        else if(br.equalsIgnoreCase("IE"))
        {
        	driver = new InternetExplorerDriver();
        }
        else
        {
        	System.out.println("invalid browser");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();

        // Open URL from properties file
        driver.get(Pro.getProperty("url"));
    }

    @AfterClass
    public void teardown()
    {
        if(driver != null)
        {
            driver.quit();
        }
    }
}