package amz.qa.testCases;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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


public class AmzProdTestPage extends AmzTestBase{
	 AmzLoginPage loginpage;    
	 HomePage homepage;
	 ProductsPage prodPage;
	 checkOutPage ckoutPage;
	 TestUtil testutil;
	
	public AmzProdTestPage() {
		super();
	}
	
	@BeforeMethod
	public void setup() throws FileNotFoundException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\kesha\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
		// driver = new ChromeDriver();
		 ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-gpu");
	        
	        driver = new ChromeDriver(options);

	
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));
		
		    testutil= new TestUtil(); 
	        loginpage = new AmzLoginPage();
	        homepage = loginpage.login(prop.getProperty("email"), prop.getProperty("password"));
	        prodPage = new ProductsPage();
	       
	        
	        	        
	       
		
	}
	
//	@Test(priority=0)
//	public void validatePageTitle() {
//		String title = prodPage.getPageTitle();
//		System.out.println(title);
//		Assert.assertEquals(title, "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in","Title not matched");
//	}
	
//	@Test(priority =1)
//	public void validateProdPageLable() {
//		String lable = prodPage.lableOfSearchedProd();
//		Assert.assertEquals(lable, "Men's running shoes");
//	    System.out.println(lable);
//	}
	
	@Test(priority=1)
	public void validateScrollPageAndBuy() throws IOException {
		 
		 homepage.searchProduct("Men's Running Shoes Nike");
		 
		 prodPage.scrollPageAndBuy();
		 
		 
		 prodPage.proceedToBuy();
		 
		 
		 
		
	}
	
	
	
	@AfterMethod
	public void tearDownMethod() {
		driver.quit();
	}

}
