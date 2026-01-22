package POMclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	

	//Locating the WebElements
	
	@FindBy(name="user_name")
	WebElement usernameTextFields;
	
	@FindBy(name="user_password")
	WebElement passwordTextFileds;
	
	@FindBy(id="submitButton")
	WebElement loginbutton;
	
	//initalizing Webelements
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsernameTextFields() {
		return usernameTextFields;
	}

	public WebElement getPasswordTextFileds() {
		return passwordTextFileds;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	public void LoginToApplication(String username,String password) {
		getUsernameTextFields().sendKeys(username);
		getPasswordTextFileds().sendKeys(password);
		getLoginbutton().click();
	}
	
}
	
