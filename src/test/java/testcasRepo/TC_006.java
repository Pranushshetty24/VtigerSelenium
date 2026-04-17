package testcasRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.vtiger.propertiesUtility.BaseClass;

import pomClasses.ContactPage;
import pomClasses.CreatingNewContactPage;
import pomClasses.HomePage;

public class TC_006 extends BaseClass{

	
	@Test


	public void CON_001() throws EncryptedDocumentException, IOException {

	      HomePage hp = new HomePage(driver);
	      hp.clickonContactMenu();
	      ContactPage con= new ContactPage(driver);
	      con.clickOnCreateNewContactIcon();
	      //String fname = eutil.getDataFromExcel("Contacts", 4, 1);
	      String lname = eutil.getDataFromExcel ("Contacts", 7, 1);
	      String title = eutil.getDataFromExcel ("Contacts", 7, 2);
	      String email = eutil.getDataFromExcel ("Contacts", 7, 3);
	      String milingcity = eutil.getDataFromExcel ("Contacts", 7, 4);
	      String milingstate = eutil.getDataFromExcel ("Contacts", 7, 5);
	      String milingcountry = eutil.getDataFromExcel ("Contacts", 7, 6);
	      CreatingNewContactPage cnlp = new CreatingNewContactPage(driver);
	      cnlp.CreatingNewContact(lname,title,email,milingcity,milingstate,milingcountry);
	}
}
