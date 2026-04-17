package com.vtiger.propertiesUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class Seleniumutility {
	/**
	 * This is a generic method to access the web application
	 * @param driver
	 * @param URL
	 */
	public void accessApplication(WebDriver driver, String url) {
		driver.get(url);
		
	}
	
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();

	}
	public void refresh(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	/**
	 * this is a generic method to give implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver,int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/**
	 * @param driver
	 * @param maxTime
	 * @param by
	 */
	public void waitForElementToBeVisible(WebDriver driver,int maxTime,By by) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(maxTime));
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
	/**
	 * this is a generic method to scroll a web page 
	 * @param driver
	 * @param element
	 */
	public void scrollingoperation(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();
	}
	/**
	 * to perform mouse hovering
	 * @param driver
	 * @param element
	 */
	public void mousehovering(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	/**
	 * to perform double click operations
	 * @param driver
	 * @param element
	 */
	public void doubleClick(WebDriver driver , WebElement element) {
		Actions act1 =new Actions(driver);
		act1.doubleClick(element).perform();
	}
	/**
	 * this method is used to select an option in dropdown using value attribute 
	 * @param dropdownEle
	 * @param value
	 */
	public void selectoptionByValue(WebElement dropdownEle,String value) {
		Select slct = new Select(dropdownEle);
		 slct.selectByValue(value);
	}
	 public void selectoptionByVisibleText(WebElement dropdownEle,String visibleText) {
		 Select slct = new Select(dropdownEle);
		 slct.selectByValue(visibleText);
	 }
	 public void selectoptionByIndexe(WebElement dropdownEle,int index) {
		 Select slct = new Select(dropdownEle);
		 slct.selectByIndex(index);
	 }
	 /**
		 * to switch the control inside a frame
		 * @param driver
		 * @param nameOrId
		 */
		public void switchToFrameUsingIndex(WebDriver driver, int frameIndex) {
			driver.switchTo().frame(frameIndex);
			
		}
		/**
		 * to switch the control inside a frame
		 * @param driver
		 * @param nameOrId
		 */
		public void switchToFrameUsingNameOrId(WebDriver driver,String nameOrId) {
			driver.switchTo().frame(nameOrId);
		}
		public void switchToFrameUsingFrameEle(WebDriver driver ,WebElement frameele) {
			driver.switchTo().frame(frameele);
		}
		
		public void acceptAlert(WebDriver driver) {
			driver.switchTo().alert().accept();
		}
		public void dismissAlert(WebDriver driver) {
			driver.switchTo().alert().dismiss();
		}
		
		public void switchToSecondTab(WebDriver driver) {
			String pid =driver.getWindowHandle();
			Set<String> allIds = driver.getWindowHandles();
			for(String id:allIds){
				if(!pid.equals(pid)) {
					driver.switchTo().window(pid);
					
				}
				
			
			}
		}
		/**
		 * this is generic method to upload a file
		 * @param fileuploadELe
		 * @param filePath
		 */
		public void uploadFile(WebElement fileuploadELe,String filePath) {
			fileuploadELe.sendKeys(filePath);
		}
		public String  WebpageScreenshot(Object sDriver,String screenshotName) throws IOException {
			TakesScreenshot ts= (TakesScreenshot)sDriver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File("C:\\Users\\APEKSHA SHETTY\\Desktop\\QA\\com.CompanyName.ProjectName\\Screensht");
			Files.copy(src, dest);
			return dest.getAbsolutePath();
			
			
			
			
		}}

