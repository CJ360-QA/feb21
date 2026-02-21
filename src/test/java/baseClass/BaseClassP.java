package baseClass;

import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassP {

	
	public static WebDriver driver;
	public static Properties prop;
	public static Logger logger;
	
	@BeforeClass
	@Parameters ({"url","browser"})
	public void setup(String url, String br) {
		if(driver==null) {
			switch(br.toLowerCase()) {
			case "chrome":WebDriverManager.chromedriver().setup();
			             ChromeOptions opt=new ChromeOptions();
			             opt.addArguments("--disable-notification");
			             driver =new ChromeDriver(opt); break;
			case "edge":driver=new EdgeDriver(); break;
			default:System.out.println("invalid browser:"+br); return;
			}
		}
		driver.get(url);
	}
}
