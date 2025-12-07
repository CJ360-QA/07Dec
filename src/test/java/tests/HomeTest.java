package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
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

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClass;
import pageObject.HomePage;

public class HomeTest extends BaseClass{
	
	@Test (priority=1, groups= {"smoke","reg"}, description="loginTest", invocationCount=3,enabled=false, timeOut=3000, dataProvider="dp",alwaysRun=true, expectedExceptions = ArithmeticException.class)
public void t001(String name, String pass) {
		
		HomePage hp=new HomePage(driver);
		hp.login(prop.getProperty("username"), pass);
		Assert.assertEquals(hp.isDisplayed(), true);
		Assert.assertTrue(hp.isSelect());
		SoftAssert sa=new SoftAssert();
		sa.assertFalse(hp.isEnabled());
		hp.multiSelect();
	}
	
	@Test (dependsOnMethods="t001", dependsOnGroups="smoke")
	public void t02() throws IOException {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		System.out.println(links.size());
		
		
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			String href=links.get(i).getAttribute("href");
			
			System.out.println(txt+"="+href);
		}
		
		for(int i=0; i<links.size(); i++) {
			if(i%2==0) {
				links.get(i).click();
			}else {
				links.get(i).clear();
			}
			
			String txt=links.get(i).getText();
			
			if(txt.contains("ink") || txt.length()==4) {
				links.get(i).click();
			}
			
			Assert.assertTrue(links.get(i).isSelected());
		}
		
		
		for(int i=0; i<links.size(); i++) {
			String href=links.get(i).getAttribute("href");
			
			if(href==null || href.isEmpty()) {
				System.out.println("link value is empty");
				continue;
			}
			
			URL linkUrl=new URL(href);
			HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
			
			conn.setReadTimeout(4000);
			conn.setConnectTimeout(4000);
			conn.connect();
			
			if(conn.getResponseCode()<400) {
				System.out.println("valid link:"+href+ "with response msg:"+ conn.getResponseMessage());
			}else {
				System.out.println("broken link:"+href+"with response code:"+conn.getResponseCode());
			}
		}
		
		for(int i=0; i<links.size(); i=i+2) {
			links.get(i).click();
		}
		
		
			
	}
	
	@Test
	public void t03() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		String s2="";
		boolean fl=false;
		for(int i=0; i<links.size(); i++) {
		
			int cc=1;
			String txt=links.get(i).getText();
			for(int j=i+1; j<links.size(); i++) {
				String txt2=links.get(j).getText();
				
				if(txt.equals(txt2)) {
					
					System.out.println("duplicate is:"+txt);
				}
			}
			
			if(!s2.contains(txt)) {
				if(cc>1) {
					s2=s2+txt+"="+cc+" ";
				}
			}
		}
	}
	
	@Test
	public void t004() {
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(30));
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20)).pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);
		Alert a=wait.until(ExpectedConditions.alertIsPresent());
		String msg=a.getText();
		if(msg.equals("sin")) {
			a.sendKeys("ok");
			a.accept();
		}else {
			a.dismiss();
		}
		driver.switchTo().frame(2);
		driver.switchTo().frame("1221");
		
		WebElement el1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(null)));
				WebElement el2=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath(null)));
				WebElement el3=driver.findElement(By.xpath(null));
				WebElement el4=wait.until(new Function<WebDriver, WebElement>(){
					public WebElement apply(WebDriver driver) {
						return driver.findElement(By.xpath(null));
					}
				});
				
				Actions act=new Actions(driver);
				
				act.moveToElement(el1).click().perform();
				act.dragAndDrop(el1, el4).click().perform();
				act.sendKeys(Keys.END).perform();
				act.clickAndHold(el1).moveToElement(el4).release().perform();
				act.moveToElement(el1).keyDown(Keys.SHIFT).click(el4).moveToElement(el3).click().moveToElement(el2).click().keyUp(Keys.SHIFT).perform();
				el2.sendKeys("path of file");
				act.sendKeys(Keys.TAB).perform();
				act.contextClick(el2).perform();
				act.doubleClick();

				
	}
	
	@Test
	public void t05() throws IOException {
		String tab1=driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("newWu.in");
		
		String tab2=driver.getWindowHandle();
		
		
		driver.switchTo().window(tab1);
		
		Set<String> tabs=driver.getWindowHandles();
		List<String> tab=new ArrayList<>(tabs);
		
		driver.switchTo().window(tab.get(2));
		Iterator<String> itt=tab.iterator();
		while(itt.hasNext()) {
			driver.switchTo().window(itt.next());
		}
		
		for(String t:tab) {
			driver.switchTo().window(t);
		}
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		String name=System.getProperty("user.dir")+"\\screenshots\\"+"lol"+Math.random()+".png";
		File trg=new File(name);
		FileUtils.copyFile(src, trg);
		
	}
	
	@Test
	public void t06() throws IOException {
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\testData\\cj.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheet("Sheet 1");
		
		int lastRow=sheet.getLastRowNum();
		int lastCell=sheet.getRow(0).getLastCellNum();
		
		for(int i=0; i<=lastRow; i++) {
			XSSFRow row=sheet.getRow(i);
			for(int j=0; j<=lastCell; j++) {
				XSSFCell cell=row.getCell(j);
				
				System.out.println(cell.toString()+"\t");
				
			}
		}
		
		wb.close();
		

	}
	
	@Test
	public void t07() throws IOException {
		FileOutputStream fos=new FileOutputStream(System.getProperty("user.dir")+"\\testData\\cj.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook();
		
		XSSFSheet sheet= wb.createSheet();
		
		XSSFRow row1=sheet.createRow(0);
		row1.createCell(0).setCellValue("109");
		row1.createCell(1).setCellValue(122);
		
		XSSFRow row2=sheet.createRow(0);
		row2.createCell(0).setCellValue(122);
		
		wb.write(fos);
	
		wb.close();
		fos.close();
	}
	
	@Test
	public void t08() {
		WebElement el1=driver.findElement(By.xpath(null));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", el1);
		js.executeScript("arguments[0].style.display='block';", el1);
		js.executeScript("arguments[0].scrollintoView(true);", el1);
		js.executeScript("window.scrollTo(0,2000)");
		
		
	}
	
	@Test
	public void t09() {
		List<WebElement> links=driver.findElements(By.xpath(null));
		
		List<String> items=new ArrayList<>();
		
		for(int i=0; i<items.size(); i++) {
			items.add(links.get(i).getText());
			
		}
		
		List<String> sorted=new ArrayList<>(items);
		
		Collections.sort(sorted);
		
		if(items.equals(sorted)) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}
	
	@Test
	public void t010() {
		List<WebElement> items=driver.findElements(By.xpath(null));
		
		for(int i=0; i<items.size(); i++) {
			String desc=items.get(i).findElement(By.xpath(".//li[@id='text']")).getText();
			String price=items.get(i).findElement(By.xpath(".//div[contains(@id,'text')]")).getText();
			
			System.out.println(desc+" "+price+"\t");
		}
		
		List<WebElement> rows=driver.findElements(By.xpath("//table[@id='text']/tbody/tr"));
		List<WebElement> header=driver.findElements(By.xpath("//table[@id='text']/thead/tr/th"));
		
		for(int i=1; i<=rows.size(); i++) {
			for(int j=1; j<=header.size(); j++) {
				String data=driver.findElement(By.xpath("//table[@id='text']/tbody/tr["+i+"]/td["+j+"]")).getText();
				System.out.println(data+"\t");
			}
		}
	}
	
	
	
	
}
