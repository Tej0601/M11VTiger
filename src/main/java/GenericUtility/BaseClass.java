package GenericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import POMclass.HomePage;
import POMclass.LoginPage;

public class BaseClass {
	
	public SeleniumUtility sUtil=new SeleniumUtility();
	public PropertiesUtility pUtil=new PropertiesUtility();
	public ExcelUtility eUtil=new ExcelUtility();
	public WebDriver driver;
	
	public static WebDriver sDriver; 	
	
	@BeforeSuite
	public void createDBConnection() {
		System.out.println("DB connection created");
	}
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void launchBrowser(@Optional("chrome") String BROWSER) throws IOException {
		if(BROWSER.equals("chrome"))
			driver = new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver = new EdgeDriver();
		else if(BROWSER.equals("firefox"))
			driver = new FirefoxDriver();
		else
			driver = new ChromeDriver();
		driver = new ChromeDriver();
		sDriver=driver; //used for listeners
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 15);
		String URL = pUtil.getDataFromPropertiesFile("url");
		sUtil.accessApplication(driver, URL);
		System.out.println("Browser launched successfully");
	}
	
	@BeforeMethod
	public void loginToApplication() throws Exception {
		String UN=pUtil.getDataFromPropertiesFile("username");
		String PW=pUtil.getDataFromPropertiesFile("password");
		LoginPage lp=new LoginPage(driver);
		lp.LoginToApplication(UN, PW);
		System.out.println("Login done successfully");
	}
	
	@AfterMethod
	public void logoutOperation() {
		HomePage hp=new HomePage(driver);
		hp.signOutoption(driver);
		System.out.println("Logout done successfully");
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
		System.out.println("Browser closed successfully");
	}
	
	@AfterSuite
	public void closeDBConnection() {
		System.out.println("DB connection closed");
	}
	
	

}
