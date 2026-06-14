package test;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.annotations.Optional;


import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;


public class BaseClass {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public WebDriver getDriver() {
        return driver.get();
    }

		 //protected WebDriver driver;
		 
		 @Parameters("browser")
		@BeforeMethod
		public void pre(@Optional("chrome") String browser) throws InterruptedException {
			 if (browser.equalsIgnoreCase("chrome")){
				 
			        System.out.println("Launching Chrome");

				 //System.setProperty("webdriver.chrome.driver", "C:\\Software\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				 WebDriverManager.chromedriver().setup();
			       // driver = new ChromeDriver();
				 driver.set(new ChromeDriver());
			 
			 } else if (browser.equalsIgnoreCase("edge"))
			    {
			        System.out.println("Launching edge");

			    	WebDriverManager.edgedriver().setup();
			    	//System.setProperty("webdriver.edge.driver", "C:\\Software\\edgedriver_win64 (1)\\msedgedriver.exe");
					
			        //driver = new EdgeDriver();
			    	driver.set(new EdgeDriver());
			    } 			 
			 
			
		//driver= new ChromeDriver();
			 getDriver().get("https://qainterview.pythonanywhere.com/");
			 getDriver().manage().window().maximize();
		
		Thread.sleep(1000);
	    System.out.println("===== SETUP END =====");

		}
		@AfterMethod
		public void post() throws InterruptedException {
			Thread.sleep(1000);
			getDriver().quit();
				
	}

}
