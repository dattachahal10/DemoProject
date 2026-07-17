package BesicTestNG;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
public class TestNGTestOne 
{
	
	WebDriver driver;
  	
	  @Test
	  public void f() {
	  	//Setting up the chrome driver exe, the second argument is the location where you have kept the driver in your system
		 // System.setProperty("webdriver.chrome.driver", "C:\\Datta_Works\\Driver\\chromedriver-win64\\chromedriver.exe");
		  //	ChromeOptions options =new ChromeOptions();
		  //	options.setBinary("C:\\Datta_Works\\Driver\\chrome-win64\\chrome.exe");
		  //	options.addArguments("--remote-allow-origins=*");
	  	 
		  
		  System.setProperty("webdriver.gecko.driver","C:\\Datta_Works\\SeleniumJava\\FireFox\\geckodriver.exe");
		  
		  
	  	//Setting the driver to chrome driver
	  	//  driver = new ChromeDriver();
		  driver = new FirefoxDriver();
	  	  String url = "https://www.google.com";
	  	  driver.get(url); 
	  	  //Capturing the title and validating if expected is equal to actual
	  	  String expectedTitle = "Google";
	  	  String actualTitle = driver.getTitle();
	  	  Assert.assertEquals(actualTitle, expectedTitle);
	    }
	  @BeforeMethod
	  public void beforeMethod() {
	  	  System.out.println("Starting the browser session");
	  }
	 
	  @AfterMethod
	  public void afterMethod() {
	  	  System.out.println("Closing the browser session");
	  	 // driver.quit();
	  }
	}
