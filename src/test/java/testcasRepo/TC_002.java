package testcasRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.vtiger.propertiesUtility.BaseClass;

import pomClasses.CreateNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

public class TC_002 extends BaseClass{
	@Test

	public void LE_002() throws EncryptedDocumentException, IOException {
		
	 HomePage hp = new HomePage(driver);
     hp.clickOnLeadsMenu();
     LeadsPage lp= new LeadsPage(driver);
     lp.clickOnCreateLeadIcon();
//     String fname = eutil.getDataFromExcel("Leads", 2, 1);
     String lname = eutil.getDataFromExcel ("Leads", 4, 1);
     String company= eutil.getDataFromExcel ("Leads", 4, 2);
     String Title= eutil.getDataFromExcel ("Leads", 4, 3);
     String LeadSource = eutil.getDataFromExcel ("Leads", 4, 4);
     String noOfEmp = eutil.getDataFromExcel ("Leads", 4, 5);
     CreateNewLeadPage cnlp = new CreateNewLeadPage(driver);
     cnlp.CreateNewLeadPage(lname,company,Title,LeadSource,noOfEmp);
}
}
	

