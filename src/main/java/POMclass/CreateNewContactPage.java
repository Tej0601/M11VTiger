package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewContactPage {

	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name="title")
	private WebElement titleTextField;
	
	@FindBy(name="department")
	private WebElement departmentTextField;
	
	@FindBy(name="email")
	private WebElement emailTextField;
	
	@FindBy(name="mobile")
	private WebElement mobileTextField;
	
	@FindBy(name="mailingcity")
	private WebElement mailingcityTextField;
	
	@FindBy(name="mailingstate")
	private WebElement mailingstateTextField;
	
	@FindBy(name="mailingcountry")
	private WebElement mailingcountryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebutton;
	
	public CreateNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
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

	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingcityTextField() {
		return mailingcityTextField;
	}

	public WebElement getMailingstateTextField() {
		return mailingstateTextField;
	}

	public WebElement getMailingcountryTextField() {
		return mailingcountryTextField;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}
	public void createNewContact(String fname,String lname,String title) {
		getFirstNameTextField().sendKeys(fname);
		getLastNameTextField().sendKeys(lname);
		getTitleTextField().sendKeys(title);
		getSavebutton().click();
	}
	public void createNewContact(String lname,String department,String email,String mobile) {
		getLastNameTextField().sendKeys(lname);
		getDepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSavebutton().click();
	}
	public void createNewContact(String lname,String department,String email,String mailingcity,String mailingstate,String mailingcountry) {
        getLastNameTextField().sendKeys(lname);
        getDepartmentTextField().sendKeys(department);
        getEmailTextField().sendKeys(email);
		getMailingcityTextField().sendKeys(mailingcity);
        getMailingstateTextField().sendKeys(mailingstate);
        getMailingcountryTextField().sendKeys(mailingcountry);
        getSavebutton().click();
          
	}
	
}