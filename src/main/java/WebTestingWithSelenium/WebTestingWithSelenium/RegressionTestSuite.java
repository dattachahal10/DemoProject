package WebTestingWithSelenium.WebTestingWithSelenium;

import org.testng.TestNG;
import org.testng.annotations.Test;

import Tests.LoginPageTest;
public class RegressionTestSuite 
{
	@Test
    public void runRegressionTests() {
        TestNG testng = new TestNG();
        testng.setTestClasses(new Class[] { LoginPageTest.class });
        testng.run();
    }
}
  