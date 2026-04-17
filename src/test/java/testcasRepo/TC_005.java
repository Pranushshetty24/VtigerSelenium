package testcasRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.vtiger.propertiesUtility.BaseClass;

import pomClasses.ContactPage;
import pomClasses.CreatingNewContactPage;
import pomClasses.HomePage;

public class TC_005 extends BaseClass{

	@Test


	public void CON_001() throws EncryptedDocumentException, IOException {

	      HomePage hp = new HomePage(driver);
	      hp.clickonContactMenu();
	      ContactPage con= new ContactPage(driver);
	      con.clickOnCreateNewContactIcon();
	      //String fname = eutil.getDataFromExcel("Contacts", 4, 1);
	      String lname = eutil.getDataFromExcel ("Contacts", 4, 1);
	      String Department = eutil.getDataFromExcel ("Contacts", 4, 2);
	      String email = eutil.getDataFromExcel ("Contacts", 4, 3);
	      String mobile = eutil.getDataFromExcel ("Contacts", 4, 4);
	      CreatingNewContactPage cnlp = new CreatingNewContactPage(driver);
	      cnlp.CreatingNewContact(lname,Department,email,mobile);
	}
}


