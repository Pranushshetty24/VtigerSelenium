package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {
	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name="title")
	private WebElement titleTextField;
	
	@FindBy(name="department")
	private WebElement testingTextField;
	
	@FindBy(name="email")
	private WebElement emailTextField;
	
	@FindBy(name="mobile")
	private WebElement mobileTextField;
	
	@FindBy(name="mailingcity")
	private WebElement mailingCityTextField;
	
	@FindBy(name="mailingstate")
	private WebElement mailingStateTextField;
	
	@FindBy(name="mailingcountry")
	private WebElement mailingCountryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void setFirstNameTextField(WebElement firstNameTextField) {
		this.firstNameTextField = firstNameTextField;
	}

	public void setLastNameTextField(WebElement lastNameTextField) {
		this.lastNameTextField = lastNameTextField;
	}

	public void setTitleTextField(WebElement titleTextField) {
		this.titleTextField = titleTextField;
	}

	public void setTestingTextField(WebElement testingTextField) {
		this.testingTextField = testingTextField;
	}

	public void setEmailTextField(WebElement emailTextField) {
		this.emailTextField = emailTextField;
	}

	public void setMobileTextField(WebElement mobileTextField) {
		this.mobileTextField = mobileTextField;
	}

	public void setMailingCityTextField(WebElement mailingCityTextField) {
		this.mailingCityTextField = mailingCityTextField;
	}

	public void setMailingStateTextField(WebElement mailingStateTextField) {
		this.mailingStateTextField = mailingStateTextField;
	}

	public void setMailingCountryTextField(WebElement mailingCountryTextField) {
		this.mailingCountryTextField = mailingCountryTextField;
	}

	public void setSaveButton(WebElement saveButton) {
		this.saveButton = saveButton;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getTestingTextField() {
		return testingTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingCityTextField() {
		return mailingCityTextField;
	}

	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}

	public WebElement getMailingCountryTextField() {
		return mailingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getContactsDropDown() {
		return getContactsDropDown();
	}
	
	/**
	 * this is a bisness library to create a new contact
	 * @param fName
	 * @param lName
	 * @param title
	 */

	public void CreatingNewContact(String fname, String lname, String title) {
		// TODO Auto-generated method stub
		getFirstNameTextField().sendKeys(fname);
		getLastNameTextField().sendKeys(lname);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
		
	}
	
	public void getCreateNewContacts(String fName,String lName,String title) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
		
	}
	
	/**
	 * this is a bisness library to create a new contact
	 * @param lName
	 * @param Department
	 * @param email
	 * @param mobile
	 */
//	public void getCreateNewContacts(String lName,String Department,String email,String mobile) {
//		getLastNameTextField().sendKeys(lName);
//		getTestingTextField().sendKeys(Department);
//		getEmailTextField().sendKeys(email);
//		getMobileTextField().sendKeys(mobile);
//		getSaveButton().click();
//		
//	}
//	
	/**
	 * this is a bisness library to create a new contact
	 * @param lName
	 * @param title
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param MailingCountry
	 */
//	public void getCreateNewContacts(String lName,String title,String email,String mailingCity,String mailingState, String MailingCountry ) {
//		getLastNameTextField().sendKeys(lName);
//		getTitleTextField().sendKeys(title);
//		getEmailTextField().sendKeys(email);
//		getMailingCityTextField().sendKeys(mailingCity);
//		getMailingStateTextField().sendKeys(mailingState);
//		getMailingCountryTextField().sendKeys(MailingCountry);
//		getSaveButton().click();
//		
//	}

	/**
	 * this is a bisness library to create a new contact
	 * @param lName
	 * @param Department
	 * @param email
	 * @param mobile
	 */
	public void CreatingNewContact(String lname, String Department, String email, String mobile) {
		getLastNameTextField().sendKeys(lname);
		getTestingTextField().sendKeys(Department);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
		
	}

	/**
	 * this is a bisness library to create a new contact
	 * @param lName
	 * @param title
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param MailingCountry
	 */
	public void CreatingNewContact(String lname, String title, String email, String milingcity, String milingstate,
			String milingcountry) {
		getLastNameTextField().sendKeys(lname);
		getTitleTextField().sendKeys(title);
		getEmailTextField().sendKeys(email);
		getMailingCityTextField().sendKeys(milingcity);
		getMailingStateTextField().sendKeys(milingstate);
		getMailingCountryTextField().sendKeys(milingcountry);
		getSaveButton().click();
		
	}
	
}