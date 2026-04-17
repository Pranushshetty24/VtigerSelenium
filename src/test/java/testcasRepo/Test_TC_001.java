package testcasRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.vtiger.propertiesUtility.BaseClass;
import com.vtiger.propertiesUtility.ListenersImplementation;

import pomClasses.CreateNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

@Listeners(ListenersImplementation.class)
public class Test_TC_001 extends BaseClass{
	@Test
	public void Leads_001() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateLeadIcon();
	//	Assert.fail();
		String fName=eutil.getDataFromExcel("Leads", 1, 1);
		String lName = eutil.getDataFromExcel("Leads", 1, 2);
		String Company = eutil.getDataFromExcel("Leads", 1, 3);

		CreateNewLeadPage cl = new CreateNewLeadPage(driver);
		cl.CreateNewLeadPage(fName, lName, Company);


	}
	@Test
	public void nischith() {
		System.out.println("he is guy");
	}
}
