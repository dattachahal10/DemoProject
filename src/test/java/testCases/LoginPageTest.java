package testCases;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



import pages.Login;
public class LoginPageTest 
{
	  private WebDriver driver;
	  private Login loginPage;
	  

	    @BeforeMethod
	    public void setUp() {
	    	System.setProperty("webdriver.gecko.driver","C:\\Datta_Works\\SeleniumJava\\FireFox\\geckodriver.exe");
	        driver  = new FirefoxDriver();	
	        loginPage = new Login(driver);
	    }
	    @Test
	    public void testValidLogin()
            {
	        loginPage.navigateTo(); //
	        loginPage.login("standard_user", "secret_sauce");
	        
	        // Verify successful login by checking URL
	        String expectedUrl = "https://www.saucedemo.com/inventory.html";
	        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login failed: URL mismatch");
	    }
	     
	    @Test
          public void testInvalidLogin() {
	        loginPage.navigateTo();
	        loginPage.login("invalid_user", "wrong_password");
	        
	        // Verify error message
	        String expectedError = "Epic sadface: Username and password do not match any user in this service";
	        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message mismatch");
	    } 
	    @AfterMethod
	    public void tearDown() 
	    {
	        if (driver != null) 
	        {
	            driver.quit();
	    }
	    }
}