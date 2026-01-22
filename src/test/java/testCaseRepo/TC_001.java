package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.BaseClass;
import POMclass.CreatingNewLeadsPage;
import POMclass.HomePage;
import POMclass.LeadsPage;

@Listeners(GenericUtility.ListenersImplementation.class)
public class TC_001 extends BaseClass{
	

//	(groups= {"Regression","Sanity"},retryAnalyzer =GenericUtility.RetryAnalyzerImplementaion.class)
	@Test
	public void LE_001() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickoncontactsMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String fname=eUtil.getSingleDataFromExcelFile("Leads", 1, 1);
		String sname=eUtil.getSingleDataFromExcelFile("Leads", 1, 2);
		String company=eUtil.getSingleDataFromExcelFile("Leads", 1, 3);
		CreatingNewLeadsPage cnlp=new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(fname, sname, company);
	}
	@Test
	public void hi() {
		System.out.println("Hello");
	}
}
