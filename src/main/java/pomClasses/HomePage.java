package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.vtiger.propertiesUtility.Seleniumutility;

public class HomePage {
	
	@FindBy(xpath="//td[@class=\"tabUnSelected\"]/a[text()='Leads']")
	private WebElement leadsMenu;
@FindBy(xpath="//td[@class=\\\"tabUnSelected\\\"]/a[text()='Contacts']")
private WebElement contactmenu;
@FindBy(xpath="//img[@src=\"themes/softed/images/user.PNG\"]")
private WebElement account;
@FindBy(xpath="//a[text()='Sign Out']")
private WebElement Signout;


public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	// TODO Auto-generated constructor stub
}

public WebElement getLeadsMenu() {
	return leadsMenu;
}
public WebElement getContactmenu() {
	return contactmenu;
}
public WebElement getAccount() {
	return account;
}
public WebElement getSignout() {
	return Signout;
}
public void clickOnLeadsMenu() {
	getLeadsMenu().click();
}
public void clickonContactMenu() {
	getContactmenu().click();
}
public void clickonAccount() {
	getAccount().click();
	
}
public void clickonSignout(WebDriver driver) {
	getSignout().click();
}
public void signOutOption(WebDriver driver) {
	Seleniumutility sutil = new Seleniumutility();
	sutil.mousehovering(driver, getAccount());
	getSignout().click();
}}


