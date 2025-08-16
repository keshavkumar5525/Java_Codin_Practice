package amz.qa.testCases;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import amaz.qa.pages.AmzLoginPage;
import amaz.qa.pages.HomePage;
import amaz.qa.pages.ProductsPage;
import amaz.qa.util.TestUtil;
import amz.qa.base.AmzTestBase;


public class AmzHomePageTest extends AmzTestBase {
	 AmzLoginPage loginpage;    
	 HomePage homepage;
	 ProductsPage prodPage;
	 String sheetName = "Sheet1";
	 TestUtil testutil;
         
   
public AmzHomePageTest() throws FileNotFoundException {
	   super();
}
@BeforeMethod
    public void setup() {
	 
    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\kesha\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
   	    driver= new ChromeDriver();
   	 
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        
        driver.get(prop.getProperty("url"));
        testutil= new TestUtil();
        loginpage = new AmzLoginPage();
        homepage = loginpage.login(prop.getProperty("email"), prop.getProperty("password"));
    	    }
    
   @Test(priority=0)
   public void validatePageTitle() {
	   String HomePageTitle= driver.getTitle();
	   System.out.println(HomePageTitle);
   }
    @Test(priority=1)
    public void validateCustName() {
    	
    	String name = homepage.getCustomerName();
    	Assert.assertEquals(name, "Hello, KESHAV", "Invalid Customer Name");
    	System.out.println("Customer Name is :" +name);
    	
    }
    @DataProvider
    public Object[][] getProdTestData(){
  	Object data[][] = TestUtil.getTestData(sheetName);
  	  return data;
    }
    @Test(priority=2, dataProvider= "getProdTestData")
    public void validateProdSearch(String productName) throws IOException {
    	loginpage = new AmzLoginPage();
    	prodPage= homepage.searchProduct(productName);
    	
    	
    }
    
    @AfterMethod
    public void tearDown() {
    	driver.quit();
    	
    }
    


}
