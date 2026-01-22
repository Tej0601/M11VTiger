package testCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.CreatingNewLeadsPage;
import POMclass.HomePage;
import POMclass.LeadsPage;

public class TC_003 extends BaseClass {
	@Test
	public void LE_003() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickonleadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String lname=eUtil.getSingleDataFromExcelFile("Leads", 7, 1);
		String company=eUtil.getSingleDataFromExcelFile("Leads", 7, 2);
		String title=eUtil.getSingleDataFromExcelFile("Leads", 7, 3);
		String mobile=eUtil.getSingleDataFromExcelFile("Leads", 7, 4);
		String email=eUtil.getSingleDataFromExcelFile("Leads", 7, 5);
		String city=eUtil.getSingleDataFromExcelFile("Leads", 7, 6);
		String state=eUtil.getSingleDataFromExcelFile("Leads", 7, 7);
		CreatingNewLeadsPage cnlp=new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(lname, company, title, mobile, email, city, state);
	}

}
