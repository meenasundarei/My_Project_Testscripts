package Integration_TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SMS_LoginTest {
	
	@Test
	public void LoginTest() throws Exception
	{
	
		FileInputStream fis = new FileInputStream(new File("./Test_configurations/Test_configurations.properties.txt"));
		Properties prop = new Properties();
		prop.load(fis);
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("Url"));
		driver.findElement(By.id("email")).sendKeys(prop.getProperty("Username"));
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
			
		Thread.sleep(5000);

		
		
		 String Actualpage = driver.findElement(By.xpath("//h1")).getText();
		 
		//validation
		 SoftAssert asrt = new SoftAssert();
		String Expectedpage = "Dashboard Preview";
		asrt.assertEquals(Actualpage, Expectedpage);
		asrt.assertAll();
//		if(Expectedpage.equals(Actualpage))
//		{
//			System.out.println("Successfully logged in");
//		}
//		else
//		{
//			System.out.println("Not matched");
//		}
		
		 driver.quit();
		
		
	}

}
