package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
public class Login 
{
	private WebDriver driver;
    private final String url = "https://www.saucedemo.com/";

    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton   = By.id("login-button");
    private By errorMessage  = By.cssSelector("h3[data-test='error']");
    
    //constructer
    
	public Login(WebDriver driver)
	{
		this.driver=driver;	
	}
    // Navigate to login page
    public void navigateTo()  
    {
        if (!driver.getCurrentUrl().equals(url))
        {
            driver.get(url);
        }
    }    
    // Perform login action
    public void login(String username,String password )
    {   driver.findElement(usernameField).sendKeys(username);
    	driver.findElement(passwordField).sendKeys(password); 
    	driver.findElement(loginButton).click(); 
    }
 // Get error message (for invalid login)
    public String getErrorMessage() 
    {
        return driver.findElement(errorMessage).getText();
    }
	
}
