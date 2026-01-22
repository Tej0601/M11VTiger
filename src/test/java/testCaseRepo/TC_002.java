package testCaseRepo;

import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.CreatingNewLeadsPage;
import POMclass.HomePage;
import POMclass.LeadsPage;

public class TC_002 extends BaseClass{
	
	@Test
	public void LE_002() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickonleadsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String lname=eUtil.getSingleDataFromExcelFile("Leads", 4, 1);
		String company=eUtil.getSingleDataFromExcelFile("Leads", 4, 2);
		String title=eUtil.getSingleDataFromExcelFile("Leads", 4, 3);
		String leadSource=eUtil.getSingleDataFromExcelFile("Leads", 4, 4);
		String mobile=eUtil.getSingleDataFromExcelFile("Leads", 4, 5);
		CreatingNewLeadsPage cnlp=new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(lname, company, title, leadSource, mobile);
	}
}
