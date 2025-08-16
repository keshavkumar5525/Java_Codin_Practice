package amaz.qa.pages;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import amaz.qa.util.TestUtil;
import amz.qa.base.AmzTestBase;

public class ProductsPage extends AmzTestBase {
	   TestUtil testutil;
	 @FindBy(xpath="(//img[@alt=(\"NIKE Revolution 7 Men's Road Running Shoes\" ) ])[1]")
	 WebElement imageOfProd;
//	 
//	 @FindBy(xpath="//a[contains(text(),'See All Buying Options')]")
//	 WebElement purchaseButton;
//	 
	 @FindBy(xpath="//input[@id='add-to-cart-button']")
	 WebElement addToCartButton;
	 @FindBy(xpath ="//h1[contains (text(), 'Checkout')]")
	 WebElement ckoutPageLable;
	
	 @FindBy(xpath="//*[@id=\"nav-cart-count\"]")
	 WebElement seeItemsInCart;
	 
	 @FindBy(xpath="//*[@name=\"proceedToRetailCheckout\"]")
	 WebElement proceedToBuyButton;
	 
	 
	 public ProductsPage() {
		  PageFactory.initElements(driver, this);
		 
	  }
	 public String getPageTitle() {
		
		 return driver.getTitle();
	 }
	 
	 
	 public String getPageUrl() {
		 return driver.getCurrentUrl();
		
	 }
	 
	 
	 public  void scrollPageAndBuy() {
		 
		 JavascriptExecutor js =  (JavascriptExecutor )driver;
		 js.executeScript("arguments[0].scrollIntoView(true)", imageOfProd);
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
	  	 wait.until(ExpectedConditions.visibilityOf(imageOfProd));
	  	 
	  	 
	  	 String mainpage = driver.getWindowHandle();
	  	 imageOfProd.click();
	  	Set<String > allPages= driver.getWindowHandles();
	  	 
	  	 for(String page: allPages) {
	  		 if(!page.equals(mainpage)) {
	  			 driver.switchTo().window(page);
	  			 break;
	  		 }
	  	 }
	  //	wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
	  	    addToCartButton.click();
	  
		 
	 }
	  
	 @SuppressWarnings("deprecation")
	public checkOutPage proceedToBuy() throws IOException {
		 
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60)); // Increased timeout to 20 seconds
		    wait.until(ExpectedConditions.elementToBeClickable(proceedToBuyButton));
//		    
		    // Store the current window handle
		    String mainWindow = driver.getWindowHandle();
		    
		    // Click the button to proceed to buy
		   // driver.manage().timeouts().pageLoadTimeout(10000, TimeUnit.MILLISECONDS);
		    driver.manage().timeouts().pageLoadTimeout(testutil.PAGE_LOAD_TIMEOUT,TimeUnit.SECONDS);
		    proceedToBuyButton.click();
		    
		    
		    // Wait for the new window or tab to open
		   // wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		    
		    // Get all window handles
		    Set<String> allWindows = driver.getWindowHandles();
		    
		    // Switch to the new window
		    for (String window : allWindows) {
		        if (!window.equals(mainWindow)) {
		            driver.switchTo().window(window);
		            break;
		        }
		    }
		    
		    // Check for alerts
		    try {
		        Alert alert = driver.switchTo().alert();
		        alert.accept(); // or alert.dismiss();
		    } catch (NoAlertPresentException e) {
		        // No alert found
		    }
		    
		    // Return the new page object
		    return new checkOutPage();
		}


		    
		  	  
		    
		  	
			
	  
	 
	

	       
}
