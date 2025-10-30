package Functionality_Testscripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class SMS_NotificationsTest {
	
	@Test
	public void NotificationTest() throws Exception
	{
	
		FileInputStream fis = new FileInputStream(new File("./Test_configurations/Test_configurations.properties.txt"));
		Properties prop = new Properties();
		prop.load(fis);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("Url"));
		driver.findElement(By.id("email")).sendKeys(prop.getProperty("Username"));
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//li[@class='dropdown notifications-menu']")).click();
		String parent_window = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[text()='View all']")).click();
		String child_window = driver.getWindowHandle();
		driver.switchTo().window(child_window);
		
		driver.findElement(By.xpath("//tbody//a[@onclick='showNotifyEvent(34)']")).click();
		
		String child_window2 = driver.getWindowHandle();
		driver.switchTo().window(child_window2);
		
		//fetch and print notification details
		List<WebElement> details = driver.findElements(By.xpath("//table[contains(@class,'table-user')]//tr"));
		for(WebElement options:details)
		{
			System.out.println(options.getText());
		}
		
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./Screenshots/Notification.png");
		
		FileHandler.copy(src, dest);
		
		driver.findElement(By.xpath("//button[@onclick='showAllNotfi1()']")).click();
		
		driver.switchTo().window(parent_window);
		
		driver.quit();
}
}
