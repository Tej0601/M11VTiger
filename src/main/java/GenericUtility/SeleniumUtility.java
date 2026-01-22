package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	
	
	/*
	 * This is a Utility method which has functionality from selenium library
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();

	}
	/*
	 * This is a generic method to access the web application in the browser
	 * @param driver
	 * @return url
	 */
	public void accessApplication(WebDriver driver,String url) {
		driver.get(url);
	}
	
	public void implicitWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	///////////////********************Mouse Actions**************//////////
	/*This is a generic method to perform mouse hovering action
	 * @param driver
	 * @param element
	 */
	public void mouseHoveringAction(WebDriver driver,WebElement element){
	Actions act=new Actions(driver);
	act.moveToElement(element).perform();
	
}
	/*This is a generic method to perform right click operation
	 * @param driver
	 * @param element
	 */
	public void rightClickOperation(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	/*This is a generic method to perform accept alert operation
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	/*This is a generic method to perform cancel alert operation
	 * @param driver
	 */
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
}
	///////////***********Frames**********//////////////
	/*This is a generic method to switch the frame using index
	 * @driver
	 * @param frameIndex
	 */
	public void switchToFramesUsingIndex(WebDriver driver, int Index) {
		driver.switchTo().frame(Index);
	}
	
	/*This is a generic method to switch the frame using name or Id attribute
	 * @driver
	 * @param nameOrId
	 */
	public void switchToFramesUsingNameOrId(WebDriver driver, String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	
	/*This is a generic method to switch the frame using frame elementt
	 * @driver
	 * @param frameEle
	 */
	public void switchToFramesUsingFrameElement(WebDriver driver, WebElement frameEle) {
		driver.switchTo().frame(frameEle);
	}
	
	/**
	 * This is generic method to select an option in dropdown by using a value attribute
	 * @param element
	 * @param valueAttribute
	 */
	public void selectOptionByValue(WebElement element, String valueAttribute) {
		Select sel=new Select(element);
		sel.selectByValue(valueAttribute);
	}
	
	/////////////////************Screenshot of WebPage**********//////////////////
	public String takeWebpageScreenshot(WebDriver driver,String screenshotName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("\\screenshots"+screenshotName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();
		
	}
	
}
