package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import GenericUtility.SeleniumUtility;

public class FacebookScenario {

	public static void main(String[] args) throws InterruptedException {
			
			SeleniumUtility sUtil=new SeleniumUtility();
			WebDriver driver=new ChromeDriver();
			Thread.sleep(2000);
			sUtil.maximizeWindow(driver);
			Thread.sleep(2000);
			sUtil.implicitWait(driver,15);
			Thread.sleep(2000);
			sUtil.accessApplication(driver, "https://www.facebook.com/");
			Thread.sleep(2000);
			WebElement ele1=driver.findElement(By.xpath("//input[@name='email']"));
			ele1.sendKeys("Tej");
			Thread.sleep(2000);
			driver.navigate().refresh();
			Thread.sleep(2000);
			ele1.sendKeys("Tej");
	}
}
