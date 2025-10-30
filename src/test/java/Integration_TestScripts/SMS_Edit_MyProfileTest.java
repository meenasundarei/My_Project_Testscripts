package Integration_TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SMS_Edit_MyProfileTest {
	
	@Test
	public void Edit_MyProfileTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[contains(text(), 'My Profile')]")).click();
		driver.findElement(By.xpath("//i[contains(@class,'glyphicon-edit')]")).click();
		WebElement phone = driver.findElement(By.id("phone1"));
		phone.clear();
		phone.sendKeys("111-111-1112");
		
		Thread.sleep(1000);
		
		Actions obj = new Actions(driver);
		
		obj.scrollByAmount(0, 500);
		
		 WebElement update_btn = driver.findElement(By.id("btnUpdate"));
		 obj.moveToElement(update_btn).click().perform();
		
		
		//validation
		String exp_phoneno = "111-111-1112";
		String act_phoneno = driver.findElement(By.id("phone")).getText();
		
		if(exp_phoneno.equals(act_phoneno))
		{
			System.out.println("Details updated successfully");
		}
		else
		{
			System.out.println("Not updated properly");
		}
		
		//fetch and print all profile details
		List<WebElement> prof_details = driver.findElements(By.xpath("//table//tr"));
		for(WebElement options:prof_details)
		{
			System.out.println(options.getText());
		}
		driver.quit();
		
		}

}
