package amz.qa.testCases;
import java.io.FileNotFoundException;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import amaz.qa.pages.AmzLoginPage;
import amaz.qa.pages.HomePage;
import amaz.qa.util.TestUtil;
import amz.qa.base.AmzTestBase;

public class AmzLoginTestPage extends AmzTestBase {
           AmzLoginPage loginpage;
           HomePage homepage;
	public AmzLoginTestPage() throws FileNotFoundException {
	super();
}
@BeforeMethod
public void setup() throws FileNotFoundException{
	  browserInitialization();
      loginpage = new AmzLoginPage();

}
@Test(priority=0)
public void validateTitle() {
	String title = loginpage.PageTitle();
	Assert.assertEquals(title, "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in");
	System.out.println(title);
}
@Test(priority=1)
public void login()  {
	
	homepage= loginpage.login(prop.getProperty("email"), prop.getProperty("password"));
}
@Test(priority=2)
public void validateUrl() {
	String url = loginpage.PageUrlAfterSignin();
	System.out.println(url);
}

@AfterMethod
public void tearDown(){
	driver.quit();
}

}
