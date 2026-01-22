package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import GenericUtility.SeleniumUtility;

public class HomePage {
	
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;

@FindBy(xpath="(//a[text()='Contacts'])[1]")
private WebElement contactsMenu;

@FindBy(xpath="//img[@src=\"themes/softed/images/user.PNG\"]")
private WebElement accountsIcon;

@FindBy(linkText="Sign Out")
private WebElement signOutoption;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getLeadsMenu() {
	return leadsMenu;
}

public WebElement getContactsMenu() {
	return contactsMenu;
}

public WebElement getAccountsIcon() {
	return accountsIcon;
}

public WebElement getSignOutoption() {
	return signOutoption;
}

public void clickonleadsMenu(){
	getLeadsMenu().click();
}
public void clickoncontactsMenu() {
	getContactsMenu().click();
}
public void signOutoption(WebDriver driver) {
	SeleniumUtility sutil= new SeleniumUtility();
	sutil.mouseHoveringAction(driver, getAccountsIcon());
	getSignOutoption().click();
}
	
}
