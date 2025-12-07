package baseClass;

import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass2 {

	
	public static WebDriver driver;
	public static Properties prop;
	public static Logger logger;
	
	@BeforeTest
	@Parameters({"url","browser"})
	public void setup(String browser, String url) {
		switch(browser.toLowerCase()) {
		case"chrome":WebDriverManager.chromedriver().setup();
		             ChromeOptions opt=new ChromeOptions();
		             opt.addArguments("--disable-notification");
		             driver=new ChromeDriver(opt); break;
		case "edge":EdgeOptions opt2=new EdgeOptions();
		            opt2.addArguments("--headless");
		            driver=new EdgeDriver(opt2); break;
		default:System.out.println("invalid browser:"+browser);
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(29));
		driver.manage().deleteAllCookies();
		}
	}
}
