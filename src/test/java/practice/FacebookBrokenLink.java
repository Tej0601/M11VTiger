package practice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FacebookBrokenLink {
	
	@SuppressWarnings("deprecation")
	@Test
	public void checkBrokenLink() throws IOException {	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	List<WebElement> allLinks=driver.findElements(By.xpath("//a"));
	for(WebElement link:allLinks) {
		String href=link.getAttribute("href");
		URL url=new URL(href);
		HttpURLConnection h=(HttpURLConnection)url.openConnection();
		h.connect();
		int statusCode=h.getResponseCode();
		if(statusCode>=400) {
			System.out.println("The broken link is:"+link.getText());
		}
		
	  }
	}
}
