package Functionality_Testscripts;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SMS_FriendsTest {


	@Test
	public void FriendsTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[text()='Friends']")).click();
		driver.findElement(By.xpath("//a[text()=' My Friends']")).click();
		
		Thread.sleep(1000);
		
		SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
		String time = date.format(new Date());
		
        TakesScreenshot ts = (TakesScreenshot) driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./Screenshots/Friends"+time+".png");
		
		FileHandler.copy(src, dest);
		
		
		//webelement screenshot
		driver.findElement(By.xpath("//span[text()='Friends']")).click();
		driver.findElement(By.xpath("//a[text()=' Add Friends']")).click();
		driver.findElement(By.xpath("//i[text()='Teachers']")).click();
		WebElement friend = driver.findElement(By.xpath("//tbody//tr[1]"));
		Actions act_obj = new Actions(driver);
		act_obj.moveToElement(friend).build().perform();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(friend));
		
		File src1 = friend.getScreenshotAs(OutputType.FILE);
		File dest1 = new File("./Screenshots/friend.png");
		FileHandler.copy(src1, dest1);
		
		
		WebElement profile1 = driver.findElement(By.xpath("//span[text()='Teacher 1fdsfhdf']"));
		act_obj.moveToElement(profile1).build().perform();
		profile1.click();
		driver.findElement(By.xpath("//a[text()='Sign out']")).click();
		
		driver.quit();
		
}
}