package pageObjects;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class LoginPage extends CommonPage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//table[@id='table']/thead/tr/th") List<WebElement> header;
	@FindBy(xpath="//table[@name='txt']/tbody/tr") List<WebElement> rows;
	
	@FindBy (xpath="//button[@id='txt']/input[@name='txt']") WebElement txtBox;
	@FindBy (xpath="//select[@id='txt']/option[@id='txt']") List<WebElement> drpDwn;
	@FindBy (xpath="//a[text()='txt']/following-sibling::img[@id='text']")WebElement fs;
	@FindBy (xpath="//span[contains(@id, 'txt')]/preceding-sibling::div[start-with(text(), 'ind')]")WebElement ps;
	@FindBy (xpath="//li[normalize-space()='txt']/parent::*[@id='txt' and @name='txt']")WebElement parent;
	@FindBy (xpath="(//label[@id='txt])[2]")WebElement index;
	@FindBy (xpath="//button[@id='txt']/ancestor::div/following::span[@id='txt']")WebElement fss;
	@FindBy (xpath="//button[@id='txt']/child::input/preceding::select[@id='txt']")WebElement ores;
	@FindBy (xpath="//a[@id='txt']/descendant::*")WebElement star;
	@FindBy (css="span[id='name']")WebElement namm;
	@FindBy (id="texti")WebElement iud;
	
	public MyAccount login(String name, String pass) {
		txtBox.sendKeys(name);
		txtBox.sendKeys(pass);
		txtBox.click();
		return new MyAccount(driver);
	}
	
	public void set() {
		Select slt=new Select(fs);
		slt.selectByContainsVisibleText("ssa");
		slt.selectByVisibleText("text");
		slt.selectByIndex(3);
		slt.selectByValue("pin");
		
		
	}
	
	public void sett() {
		Select slt=new Select(fs);
		int dup=0;
		boolean fl=false;
		List<WebElement> opts=slt.getOptions();
		List<String> items=new ArrayList<>();
		for(int i=0; i<opts.size(); i++) {
			String txt=opts.get(i).getText();
			items.add(txt);
			
			if(txt.contains("indian") || txt.length()==4 || txt.endsWith("pin") || txt.startsWith("kn")) {
				slt.selectByVisibleText(txt);
			}
			for(int j=i+1; j<opts.size(); j++) {
				String txt2=opts.get(i).getText();
				
				if(txt.equals(txt2)) {
					dup++;
					fl=true;
				}
			}
		Assert.assertEquals(fs.isDisplayed(), true);
		Assert.assertTrue(driver.getTitle().contains("ind"));
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(fs.getText().contains("tesx"));
		sa.assertAll();
			
			
		}
		
		List<String> sorted=new ArrayList<>(items);
		
		Collections.sort(sorted);
		if(items.equals(sorted)) {
			System.out.println("sorted");
		}else {
			System.out.println("not");
		}
		
		
	}
	
	
	public boolean isMulti() {
		Select slt=new Select(fs);
		boolean fl=slt.isMultiple();
		return fl;
		
	}
	
	public boolean title(String txt) {
		boolean fl=driver.getTitle().contains(txt);
		return fl;
	}
	
	public boolean isDis() {
		boolean fl=fs.isDisplayed();
		return fl;
	}
	
	public boolean isEnable() {
		boolean fl=fs.isEnabled();
		return fl;
	}
	public boolean isSel() {
		boolean fl=fs.isSelected();
		return fl;
	}
	public boolean verifyTxt(String txt) {
		boolean fl=fs.getText().endsWith(txt);
		return fl;
	}
	
	public void mouse() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		Wait<WebDriver> mywait=new FluentWait<WebDriver> (driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
		 Actions act=new Actions(driver);
		 WebElement el1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(null)));
				 WebElement el2=wait.until(ExpectedConditions.elementToBeClickable(By.xpath(null)));
				 WebElement el3=wait.until(new Function<WebDriver, WebElement>(){
					 public WebElement apply(WebDriver driver) {
						 return driver.findElement(By.xpath(null));
					 }
				 });
						 
				 WebElement el4=driver.findElement(By.xpath(null));
		int attempt=0;
		int maxRetry=3;
		while(attempt<maxRetry) {
				 try {		 
		act.moveToElement(el1).moveToElement(el2).perform();
		act.dragAndDrop(el3, el4).perform();
		act.sendKeys(Keys.ENTER).perform();
		el1.sendKeys("path");
		el1.sendKeys(Keys.END);
		act.clickAndHold(el1).moveToElement(el4).release().perform();
		act.moveToElement(el1).keyDown(Keys.SHIFT).click().moveToElement(el3).moveToElement(el4).keyUp(Keys.SHIFT).click().perform();
		act.contextClick(el4).perform();
		act.doubleClick(el4).perform();
		break;
		} catch (StaleElementReferenceException e) {
		       attempt++;	
		}
		}
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", el1);
		js.executeScript("arguments[0].style.display='block';", el1);
		js.executeScript("arguments[0].removeAttribute('readonly')", el1);
		js.executeScript("arguments[0].scrollIntoView(true);", el1);
		js.executeScript("window.scrollTo(0, 500);");
		
		
		Alert a=wait.until(ExpectedConditions.alertIsPresent());
		String msg=a.getText();
		if(msg.contains("ini") || msg.length()==4 || msg.endsWith("in")) {
			a.sendKeys("ini");
			a.accept();
		}else {
			a.dismiss();
		}
		
		driver.switchTo().frame(el1);
		driver.switchTo().frame("ind12");
		driver.switchTo().frame(3);
		
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		
		
		Set<String> tabs=driver.getWindowHandles();
		List<String> tab=new ArrayList<>(tabs);
		driver.switchTo().window(tab.get(2));
		
		String tab1=driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		Iterator<String> itt=tabs.iterator();
		while(itt.hasNext()) {
			driver.switchTo().window(itt.next());
		}
		
		for(String data:tabs) {
			driver.switchTo().window(data);
		}
	}
	
	public void thandle() {
		String data = "";
		for(int i=1; i<=header.size(); i++) {
			for(int j=1; j<=rows.size(); j++) {
				data=driver.findElement(By.xpath("//table[@id='txt']/tbody/tr["+i+"]/td["+j+"]")).getText();
				
				
			}
		}
		
		if(data.contains("india")) {
			System.out.println(true);
		}
		
		
		for(int i=0; i<drpDwn.size(); i++) {
			String desc=drpDwn.get(i).findElement(By.xpath(".//span[@id='txt']")).getText();
			String price=drpDwn.get(i).findElement(By.xpath(".//span[@id='txt']")).getText();
			
			System.out.println(desc+" "+price+"\t+");
		}
	}
		
		public void linkCapture() throws IOException {
			List<WebElement> links=driver.findElements(By.tagName("a"));
			
			System.out.println(links.size());
			
			for(int i=0; i<links.size(); i++) {
				String text=links.get(i).getText();
				String href=links.get(i).getAttribute("href");
				
				if(text.contains("in") || text.equals("in") || text.length()==4) {
					links.get(i).click();
				}
				if(links.get(i).isDisplayed()) {
					System.out.println(text);
				}
				if(links.get(i).isEnabled()) {
					System.out.println(text);
				}
				if(links.get(i).isSelected()) {
					System.out.println(text);
				}
				links.get(i).click();
				
				if(i%2==0) {
					links.get(i).click();
				}
				
			
			
		}
			
			for(int i=0; i<links.size(); i=i+2) {
				links.get(i).click();
			}
			
			for(int i=0; i<links.size(); i++) {
				String href=links.get(i).getAttribute("href");
				for(int j=i+1; j<links.size(); j++) {
					String href2=links.get(j).getAttribute("href");
					
					if(href.equals(href2)) {
						System.out.println("dup is:"+href);
					}
				}
				
				if(href.isEmpty() || href==null) {
					System.out.println("this link value is empty:"+href);
					continue;
				}
				
				URL linkUrl=new URL(href);
				HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
				conn.setConnectTimeout(50000);
				conn.setReadTimeout(40000);
				conn.connect();
				
				if(conn.getResponseCode()>400) {
					System.out.println("broken link is:"+href+"with response msg:"+conn.getResponseMessage());
				}else {
					System.out.println("valid link:"+href+" with response code:"+conn.getResponseCode());
				}
			}
			
			
		
	}
	
	
	
	
	
	
	
	
	
}
