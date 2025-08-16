package amaz.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import amz.qa.base.AmzTestBase;

public class checkOutPage extends AmzTestBase {

	
	public checkOutPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//h1[contains (text(), 'Checkout')]")
	WebElement ckoutPageLable;
	
	
	 public String PageUrl() {
   	  String url= driver.getCurrentUrl();
   	  return url;
     }
	 
	  public String PageLable() {
		 String lable =  ckoutPageLable.getText();
		  return lable;
	  }

}
     