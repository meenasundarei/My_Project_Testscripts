package Integration_TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SMS_EventTest {
	
	@Test
	public void LoginTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[text()='Events']")).click();
		driver.findElement(By.xpath("//a[text()=' My Events']")).click();
		driver.findElement(By.xpath("//a[text()=' Create Event ']")).click();
		
		driver.findElement(By.id("title")).sendKeys("Dance");
		
		WebElement category_dropdown = driver.findElement(By.id("category"));
		Select category_obj = new Select(category_dropdown);
		category_obj.selectByValue("1");
		
		driver.findElement(By.id("reservationtime")).click();
		driver.findElement(By.xpath("//div[@class='calendar first left']//td[@data-title='r3c1']")).click();
		driver.findElement(By.xpath("//div[@class='calendar second right']//td[@data-title='r3c1']")).click();
		driver.findElement(By.xpath("//button[text()='Apply']")).click();
		driver.findElement(By.id("note")).sendKeys("All are invited");
		driver.findElement(By.id("colorF")).sendKeys("red");
		driver.findElement(By.id("btnSubmit3")).click();
		
		driver.findElement(By.xpath("//span[text()='Dashboard']")).click();
		
		
		Actions act_obj= new Actions(driver);
		act_obj.scrollByAmount(0, 500);
		
		WebElement element = driver.findElement(By.id("td_24"));
		act_obj.scrollToElement(element).build().perform();
		Thread.sleep(3000);
		WebElement date = driver.findElement(By.xpath("//td[@id='td_22']"));
		String event = date.getAttribute("onclick");
		System.out.println(event);		
		driver.quit();

}
}