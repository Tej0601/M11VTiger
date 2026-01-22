package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertiesUtility;
import GenericUtility.SeleniumUtility;
import POMclass.CreatingNewLeadsPage;
import POMclass.HomePage;
import POMclass.LeadsPage;
import POMclass.LoginPage;

public class TC_001Practice {
	

	@Test
	public void testCase1() throws Exception {
		SeleniumUtility sUtil=new SeleniumUtility();
		PropertiesUtility pUtil=new PropertiesUtility();
		ExcelUtility eUtil=new ExcelUtility();
		String URL =pUtil.getDataFromPropertiesFile("url");
		String UN = pUtil.getDataFromPropertiesFile("username");
		String PWD= pUtil.getDataFromPropertiesFile("password");
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		sUtil.accessApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
		lp.LoginToApplication(UN, PWD);
		HomePage hp=new HomePage(driver);
		hp.clickoncontactsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		CreatingNewLeadsPage cnlp=new CreatingNewLeadsPage(driver);
		String fName=eUtil.getSingleDataFromExcelFile("Leads", 1, 1);
		String lName=eUtil.getSingleDataFromExcelFile("Leads", 1, 2);
		String company=eUtil.getSingleDataFromExcelFile("Leads", 1, 3);
		cnlp.createNewLead(fName, lName, company);
		hp.signOutoption(driver);
		driver.quit();
		
	}
}
