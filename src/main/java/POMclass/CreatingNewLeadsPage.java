package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.SeleniumUtility;

public class CreatingNewLeadsPage {

	/**
	 * This is a Creating new leads page POM class
	 */
	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;

	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name="company")
	private WebElement companyTextField;
	
	@FindBy(id="designation")
	private WebElement titleTextField;
	
	@FindBy(name="leadsource")
	private WebElement leadsourcedropdown;
	
	@FindBy(id="mobile")
	private WebElement mobileTextField;
	
	@FindBy(id="email")
	private WebElement emailTextField;
	
	@FindBy(id="city")
	private WebElement cityTextField;
	
	@FindBy(id="state")
	private WebElement stateTextField;
	
	@FindBy(xpath="//input[@title=\'Save [Alt+S]\']")
	private WebElement savebutton;
	
	public CreatingNewLeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getCompanyTextField() {
		return companyTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getLeadsourcedropdown() {
		return leadsourcedropdown;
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

	public WebElement getSavebutton() {
		return savebutton;
	}
	public void createNewLead(String fname,String lname,String company) {
		getFirstNameTextField().sendKeys(fname);
		getLastNameTextField().sendKeys(lname);
		getCompanyTextField().sendKeys(company);
		getSavebutton().click();
	}
	public void createNewLead(String lname,String company,String title,String leadsource,String mobile ) {
		getLastNameTextField().sendKeys(lname);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.selectOptionByValue(getLeadsourcedropdown(), leadsource);
		getMobileTextField().sendKeys(mobile);
		getSavebutton().click();
	}
	public void createNewLead(String lname,String company,String title,String mobile,String email,String city,String state) {
		getLastNameTextField().sendKeys(lname);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		getMobileTextField().sendKeys(mobile);
		getEmailTextField().sendKeys(email);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getSavebutton().click();
	}
	
	
}
