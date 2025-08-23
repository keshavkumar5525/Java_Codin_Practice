package amz.qa.testCases;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import amaz.qa.pages.AmzLoginPage;
import amaz.qa.pages.HomePage;
import amaz.qa.pages.ProductsPage;
import amaz.qa.pages.checkOutPage;
import amaz.qa.util.TestUtil;
import amz.qa.base.AmzTestBase;
import java.io.File;
import java.io.FileNotFoundException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class CkOutPageTest extends AmzTestBase {
	 AmzLoginPage loginpage;    
	 HomePage homepage;
	 ProductsPage prodPage;
	 checkOutPage ckoutPage;
	 TestUtil testutil;
	
	public CkOutPageTest() {
		super();
	}
	
	
	@BeforeMethod
	public void setup() throws FileNotFoundException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\kesha\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		 driver = new ChromeDriver();
	
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));
		
		    testutil= new TestUtil(); 
	        loginpage = new AmzLoginPage();
	        ckoutPage=  new checkOutPage();
	        
	        homepage = loginpage.login(prop.getProperty("email"), prop.getProperty("password"));
	        prodPage = new ProductsPage();
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));
	}
	
	@Test(priority =0)
	public void validatePageUrl() throws IOException {
		
         homepage.searchProduct("Men's Running Shoes Nike");
		 
		 prodPage.scrollPageAndBuy();
		 
		 prodPage.proceedToBuy();
		 
		String pUrl =  ckoutPage.PageUrl();
		System.out.println(pUrl);
		//write assertion for this
//		String lbl = ckoutPage.PageLable();
//		Assert.assertEquals(lbl, "Checkout", "Lable not matched");
		
		File ss = (File) ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File destFile = new File("C:\\Users\\kesha\\eclipse-workspace\\AmazonTest\\src\\main\\java\\screenshots\\checkoutPage.png");
		FileUtils.copyFile(ss, destFile);
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
}
