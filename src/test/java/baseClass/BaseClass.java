package baseClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	
	public static WebDriver driver;
	public static Properties prop;
	public static Logger logger;
	
	
	@BeforeClass
	public void setup() {
		logger=LogManager.getLogger(this.getClass());
		if(driver==null) {
			try {
				prop=new Properties();
				FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\test\\resources\\configProp\\config.properties");
				prop.load(fis);
			}catch (IOException e) {
				
				throw new RuntimeException("failed to get config prop:"+e.getMessage());
			}
			String browser=prop.getProperty("browser");
			
			if(browser.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions opt=new ChromeOptions();
				opt.addArguments("--disable-notification");
				opt.addArguments("--start-maximized");
				driver=new ChromeDriver(opt);
			}else if(browser.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				EdgeOptions opt=new EdgeOptions();
				opt.addArguments("--incognito");
				opt.addArguments("--headless");
				driver=new EdgeDriver(opt);
			}else {
				throw new RuntimeException("invalid Browser:"+browser);
			}
			
			driver.get(prop.getProperty("url"));
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().deleteAllCookies();
			Cookie coc=driver.manage().getCookieNamed("SessionId");
		}
			
	}
	
	
	@AfterClass
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	@DataProvider (name="dp", indices= {0,2,4,5,6,7})
	public Object[][] loginData(){
		Object data[][]= {{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"},
				{"username", "password"}
		};
		return data;
	}
	
	
	public String captureScreen(String ss) throws IOException{
		String time=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		String fileDrop=System.getProperty("user.dir")+"\\screenshots\\"+ss+time+Math.random()+".png";
		File trg=new File(fileDrop);
		FileUtils.copyFile(src, trg);
		return fileDrop;
		
	}
}
