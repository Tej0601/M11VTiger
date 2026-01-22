package testCaseRepo;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.ContactsPage;
import POMclass.CreateNewContactPage;
import POMclass.HomePage;

@Listeners(GenericUtility.ListenersImplementation.class)
public class TC_004 extends BaseClass{

	@Test
	public void CON_001() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickoncontactsMenu();
		ContactsPage cp= new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		Assert.fail();
		String fName=eUtil.getSingleDataFromExcelFile("Contacts", 1, 1);
		String lName=eUtil.getSingleDataFromExcelFile("Conatcts", 1, 2);
		String title=eUtil.getSingleDataFromExcelFile("Contacts", 1, 3);
		CreateNewContactPage cncp=new CreateNewContactPage(driver);
		cncp.createNewContact(fName, lName, title);
		
	}
}
