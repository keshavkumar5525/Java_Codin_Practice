package amaz.qa.pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;

import amaz.qa.util.TestUtil;
import amz.qa.base.AmzTestBase;

public class HomePage extends AmzTestBase {
	@FindBy(xpath= "//i[@class=\"hm-icon nav-sprite\"]")
	 WebElement menuBar;
	
    @FindBy(xpath= "//div[@id =\"hmenu-customer-name\"]")
     WebElement customerName;
    
    @FindBy(xpath ="//div[@class=\"nav-sprite hmenu-close-icon\"]")
     WebElement closeIcon;
    
    @FindBy(xpath ="//*[@id=\"twotabsearchtextbox\"]")
     WebElement searchBar;
    
    @FindBy(xpath ="//input[@id=\"nav-search-submit-button\"]")
     WebElement submitButton;
    
   

  public HomePage() {
	  PageFactory.initElements(driver, this);
	 
  }
  //Actions
  
  public String getCustomerName() {
	 menuBar.click();
	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
  	 wait.until(ExpectedConditions.visibilityOf(customerName));
	 String custName= customerName.getText();
	 closeIcon.click();
	 return custName;
	  
	    
  }
  
  
	  
  public ProductsPage searchProduct(String prodName) throws IOException {
	  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
	  wait.until(ExpectedConditions.visibilityOf(searchBar));
	  searchBar.click();
	  searchBar.sendKeys(prodName);
	  
	  submitButton.click();
	     
	 
	return new ProductsPage();

	 
  }	  
  

  
  
  
  
}
