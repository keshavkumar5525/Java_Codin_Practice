package amaz.qa.pages;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import amz.qa.base.AmzTestBase;

public class AmzLoginPage extends AmzTestBase {
	
	//PageFactory or Object Repository
	@FindBy(xpath ="//span[@id=\"nav-link-accountList-nav-line-1\"]")
		WebElement signinButton;
		
	@FindBy(name="email")
	  WebElement email;
	
	@FindBy(id="continue")
	WebElement continueButton;
	
	@FindBy(xpath="//input[@id=\"ap_password\"]")
	WebElement password;
	
	@FindBy(xpath="//span[@id=\"glow-ingress-line1\"]")
	WebElement deliveryname;
	
	@FindBy(xpath="//input[@id=\"signInSubmit\"]")
		WebElement pwdSignin;
	


//initializing the Page Objects
 public AmzLoginPage() {
	  
	 PageFactory.initElements(driver, this);
	  
	 
 }
 
 //Actions
 public String PageTitle(){
		return driver.getTitle();
	}
 public HomePage login(String property1, String property2)  {
	 signinButton.click();
	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
	 wait.until(ExpectedConditions.visibilityOf(email));
	 email.clear();
	 email.sendKeys(property1);
	 continueButton.click();
	 wait.until(ExpectedConditions.visibilityOf(password));
	 password.clear();
	 password.sendKeys(property2);
	 wait.until(ExpectedConditions.visibilityOf(pwdSignin));
	 pwdSignin.click();
	 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));
	 return new HomePage();
	
 }
 public String PageUrlAfterSignin() {
	 return driver.getCurrentUrl();
 }


 
 
 
 

 
 
 
 
}