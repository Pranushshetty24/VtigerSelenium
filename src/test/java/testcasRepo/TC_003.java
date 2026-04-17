package testcasRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.vtiger.propertiesUtility.BaseClass;

import pomClasses.CreateNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

public class TC_003 extends BaseClass{
	@Test
	
	public void LE_003() throws EncryptedDocumentException, IOException {
		
		
		 HomePage hp = new HomePage(driver);
	     hp.clickOnLeadsMenu();
	     LeadsPage lp= new LeadsPage(driver);
	     lp.clickOnCreateLeadIcon();
//	     String fname = eutil.getDataFromExcel("Leads", 2, 1);
	     String lname = eutil.getDataFromExcel ("Leads", 7, 1);
	     String company= eutil.getDataFromExcel ("Leads", 7, 2);
	     String mobile= eutil.getDataFromExcel ("Leads", 7, 3);
	     String Email = eutil.getDataFromExcel ("Leads", 7, 4);
	     String city = eutil.getDataFromExcel ("Leads", 7, 5);
	     String State = eutil.getDataFromExcel ("Leads", 7, 6);
	     String Country = eutil.getDataFromExcel ("Leads", 7, 7);
	     CreateNewLeadPage cnlp = new CreateNewLeadPage(driver);
	     cnlp.CreateNewLeadPage(lname,company,mobile,Email,city,State,Country);
	}

}

