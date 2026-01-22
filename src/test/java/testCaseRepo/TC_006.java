package testCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.ContactsPage;
import POMclass.CreateNewContactPage;
import POMclass.HomePage;

public class TC_006 extends BaseClass{
	
	@Test
	public void CON_003() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickoncontactsMenu();
		ContactsPage cp= new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String lName=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 1);
		String department=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 2);
		String email=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 3);
		String mailingcity=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 4);
		String mailingstate=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 5);
		String mailingcountry=eUtil.getSingleDataFromExcelFile("Conatcts", 7, 6);
        CreateNewContactPage cncp=new CreateNewContactPage(driver);
        cncp.createNewContact(lName, department, email, mailingcity, mailingstate, mailingcountry);
        
	}

}
