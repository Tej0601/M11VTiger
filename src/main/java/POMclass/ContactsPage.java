package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	/**
	 * This is Contacts page POM class
	 */
	@FindBy(xpath="//img[@title=\'Create Contact...\']")
	private WebElement createnewContactIcon;
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreatenewContactIcon() {
		return createnewContactIcon;
	}
	
	/**
	 * this is a bussiness library to click on create new contact icon
	 */
	public void clickOnCreateNewContactIcon() {
		getCreatenewContactIcon().click();
	}
	
}
