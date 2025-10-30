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
import org.testng.annotations.Test;

public class SMS_PettycashTest {
	
	@Test
	public void PettycashTest() throws Exception
	{
	
		FileInputStream fis = new FileInputStream(new File("./Test_configurations/Test_configurations.properties.txt"));
		Properties prop = new Properties();
		prop.load(fis);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//login as admin
		driver.get(prop.getProperty("Url"));
		driver.findElement(By.id("email")).sendKeys(prop.getProperty("Usrn"));
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("pswd"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='Petty Cash']")).click();
		
		Actions act_obj = new Actions(driver);
		//act_obj.scrollByAmount(0, 500);
		//Thread.sleep(2000);
		//act_obj.scrollByAmount(0, 500);
		
		//Thread.sleep(3000);
		
		WebElement pageno=driver.findElement(By.xpath("//a[contains(text(),'2')]"));
		act_obj.scrollByAmount(0, 500);
		Thread.sleep(1000);
		act_obj.scrollToElement(pageno).build().perform();
		pageno.click();
		Thread.sleep(1000);
		String parent_window=driver.getWindowHandle();
		driver.findElement(By.xpath("//a[@id='aApprove_15']")).click();
		
		String child_window=driver.getWindowHandle();
		driver.switchTo().window(child_window);
		driver.findElement(By.id("btnYesApprove")).click();
		driver.switchTo().window(parent_window);
		
		//act_obj.scrollByAmount(0, -500);
		Thread.sleep(1000);
		
		WebElement profile = driver.findElement(By.xpath("//span[text()='Ingenious Developer1']"));
		act_obj.scrollToElement(profile).build().perform();
		profile.click();
		driver.findElement(By.xpath("//a[contains(text(),'Sign out')]")).click();
		
		//login as teacher
		driver.findElement(By.id("email")).sendKeys(prop.getProperty("Username"));
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("Password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='My Petty Cash']")).click();
		 WebElement status = driver.findElement(By.xpath("//td[@id='td_paid_6']"));
		String act_txt = status.getText();
		
		if(act_txt.equals("10.00"))
		{
			System.out.println("Verified");
		}
		else
		{
			System.out.println("Not Verified");
		}
		
		driver.quit();
}
}