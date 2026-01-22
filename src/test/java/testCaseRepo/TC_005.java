package testCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.ContactsPage;
import POMclass.CreateNewContactPage;
import POMclass.HomePage;

public class TC_005 extends BaseClass {

	@Test
	public void CON_002() throws Exception {
		HomePage hp = new HomePage(driver);
		hp.clickoncontactsMenu();
		ContactsPage cp=new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String lName=eUtil.getSingleDataFromExcelFile("Contacts", 4, 1);
		String dept=eUtil.getSingleDataFromExcelFile("Contacts", 4, 2);
		String email=eUtil.getSingleDataFromExcelFile("Contacts", 4, 3);
		String  mobile=eUtil.getSingleDataFromExcelFile("Conatcts", 4, 4);
		CreateNewContactPage cncp=new CreateNewContactPage(driver);
		cncp.createNewContact(lName, dept, email, mobile);
	}
}
