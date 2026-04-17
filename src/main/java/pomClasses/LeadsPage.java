package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/*
 * this is pom class for leads web page 
 * @author Pranush R Shetty
 * @version 26-03-27
 */

public class LeadsPage {

	@FindBy(xpath="//img[@title='Create Lead...']")
	private WebElement createLead;

	public LeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getCreateLead() {
		return createLead;
	}

	public void clickOnCreateLeadIcon() {
		getCreateLead().click();
		
	}
	
	
	
	
}
