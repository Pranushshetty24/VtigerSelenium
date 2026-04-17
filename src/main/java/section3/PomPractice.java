package section3;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.vtiger.propertiesUtility.ExcelUtility;

import com.vtiger.propertiesUtility.PropertiesUtility;

import com.vtiger.propertiesUtility.Seleniumutility;


import pomClasses.CreateNewLeadPage;

import pomClasses.HomePage;
import pomClasses.LeadsPage;

import pomClasses.loginPage;

public class PomPractice {
	
	@FindBy(name = "user_name")
	WebElement usernameTF;
	
	public PomPractice(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		PropertiesUtility putil = new PropertiesUtility();
		String url = putil.getDataFromProperties("url");
		String un = putil.getDataFromProperties("username");
		String pwd = putil.getDataFromProperties("password");
		Seleniumutility sutil = new Seleniumutility();
		WebDriver driver = new ChromeDriver();
		sutil.accessApplication(driver,url);
		sutil.maximizeWindow(driver);
		sutil.implicitWait(driver, 15);
	//	WebElement uernameTF = driver.findElement(By.name("user_name"));
//		POMPractice p = new POMPractice(driver);
//		p.usernameTF.sendKeys(un);
//		Thread.sleep(2000);
//		sutil.refreshwebpage(driver);
//		Thread.sleep(2000);
//		p.usernameTF.sendKeys(un); 

		loginPage ln = new loginPage(driver);
		ln.loginToApplication(un, pwd);
				
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
				
		LeadsPage lep = new LeadsPage(driver);
//		lep.getCreateNewLeadIcon().click();
		lep.clickOnCreateLeadIcon();
		
		ExcelUtility eutil = new ExcelUtility();
		String fname = eutil.getDataFromExcel("Leads", 1, 1);
		String lname = eutil.getDataFromExcel("Leads", 1, 2);
		String company = eutil.getDataFromExcel("Leads", 1, 3);
		CreateNewLeadPage cnlp = new CreateNewLeadPage(driver);
		cnlp.CreateNewLeadPage(fname, lname, company);
		hp.signOutOption(driver);
		driver.quit();
	}


}
