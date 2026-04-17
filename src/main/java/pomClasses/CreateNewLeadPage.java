package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.vtiger.propertiesUtility.Seleniumutility;

public class CreateNewLeadPage {
	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;

	@FindBy(name="lastname")
	private WebElement lastnameTextField;
	
	@FindBy(id="designation")
	private WebElement titleTextField;
	
	@FindBy(name="company")
	private WebElement companyTextField;
	
	@FindBy(name="leadsource")
	private WebElement leadsourceTextField;
	
	@FindBy(name="noofemployees")
	private WebElement noOfemployeeTextField;
	
	@FindBy(name="mobile")
	private WebElement mobileTextField;
	
	
	@FindBy(name="email")
	private WebElement emailTextField;
	
	
	@FindBy(name="city")
	private WebElement cityTextField;
	
	@FindBy(name="state")
	private WebElement stateTextField;
	
	@FindBy(name="country")
	private WebElement countryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	
	public CreateNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}



	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}



	public WebElement getLastnameTextField() {
		return lastnameTextField;
	}



	public WebElement getTitleTextField() {
		return titleTextField;
	}



	public WebElement getCompanyTextField() {
		return companyTextField;
	}



	public WebElement getLeadsourceTextField() {
		return leadsourceTextField;
	}



	public WebElement getNoOfemployeeTextField() {
		return noOfemployeeTextField;
	}



	public WebElement getMobileTextField() {
		return mobileTextField;
	}



	public WebElement getEmailTextField() {
		return emailTextField;
	}



	public WebElement getCityTextField() {
		return cityTextField;
	}



	public WebElement getStateTextField() {
		return stateTextField;
	}



	public WebElement getCountryTextField() {
		return countryTextField;
	}



	public WebElement getSaveButton() {
		return saveButton;
	}
	/**
	 * this is the business library
	 * @param fName
	 * @param lName
	 * @param company
	 */
	public void CreateNewLeadPage(String fName,String lName, String company) {
		getFirstNameTextField().sendKeys(fName);
		getLastnameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getSaveButton().click();
		
	}
	public void CreateNewLeadPage(String lName, String company,String title,String leadsource, String noOfemp) {
		getLastnameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		new Seleniumutility().selectoptionByValue(getLeadsourceTextField(), leadsource);
		getLeadsourceTextField().sendKeys(leadsource);
		getNoOfemployeeTextField().sendKeys(noOfemp);
		getSaveButton().click();
		
	}
	public void CreateNewLeadPage(String lName, String company,String mob,String email,String city ,String state,String country) {
		getLastnameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getMobileTextField().sendKeys(mob);
		getEmailTextField().sendKeys(email);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getCountryTextField().sendKeys(country);
		getSaveButton().click();
	
	}



	
	
	
}
