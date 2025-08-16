package amz.qa.base;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import amaz.qa.util.TestUtil;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.*;
public class AmzTestBase {
	 public static WebDriver driver;
	 public static Properties prop;
	 
	
	public AmzTestBase() {
		  prop = new Properties();
		  try {
		  FileInputStream ip = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\amz\\qa\\config\\properties");
		  prop.load(ip);
}
		  catch(FileNotFoundException e) {
			  e.printStackTrace();
		  }
		  catch (IOException e) {
			e.printStackTrace();
		}
		
	  }
		 @SuppressWarnings("deprecation")
		public	void browserInitialization() {
		String bName = prop.getProperty("browser");
		
		 if(bName.equalsIgnoreCase("chrome")) {
			 driver = new ChromeDriver();
		 
			WebDriverManager.chromedriver().setup();
		 }
		 
		 else if(bName.equalsIgnoreCase("firefox")){
				
			driver = new FirefoxDriver(); 
			WebDriverManager.firefoxdriver().setup();
		 }
		 
		 driver.manage().window().maximize();
		 driver.manage().deleteAllCookies();
		 driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(TestUtil.PAGE_LOAD_TIMEOUT));
		 driver.manage().timeouts().implicitlyWait(Duration.ofMillis(TestUtil.IMPLICIT_WAIT));
		 
		 driver.get(prop.getProperty("url"));
		 
	 }
	 


}
