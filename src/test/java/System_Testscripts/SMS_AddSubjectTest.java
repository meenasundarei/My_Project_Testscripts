package System_Testscripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SMS_AddSubjectTest {

	@Test
	public void SubjectTest() throws Exception
	{
	
		FileInputStream fis = new FileInputStream(new File("./Test_configurations/Test_configurations.properties.txt"));
		Properties prop = new Properties();
		prop.load(fis);
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//login as admin
		driver.get(prop.getProperty("Url"));
		driver.findElement(By.id("email")).sendKeys(prop.getProperty("Usrn"));
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("pswd"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//span[text()='Subject']")).click();
		driver.findElement(By.id("name")).sendKeys("Craft");
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
		
		Actions act_obj = new Actions(driver);
		act_obj.scrollByAmount(0, 500);
		
		Thread.sleep(4000);
		WebElement page = driver.findElement(By.xpath("//a[text()='2']"));
		act_obj.scrollToElement(page).build().perform();
		page.click();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./Screenshots/SubjectTable.png");
		
		FileHandler.copy(src, dest);
		
		driver.findElement(By.xpath("//span[text()='Subject Routing']")).click();
		
		String parent_window = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[@data-id='1']")).click();
		String child_window = driver.getWindowHandle();
		driver.switchTo().window(child_window);
		
		WebElement grade_dropdown = driver.findElement(By.id("grade"));
		Select grade_obj = new Select(grade_dropdown);
		grade_obj.selectByValue("11");
		
		WebElement subj_dropdown = driver.findElement(By.id("subject"));
		Select subj_obj = new Select(subj_dropdown);
		subj_obj.selectByValue("15");
		
		WebElement teacher_dropdown = driver.findElement(By.id("teacher"));
		Select teacher_obj = new Select(teacher_dropdown);
		teacher_obj.selectByValue("10");
		
		driver.findElement(By.id("fee")).sendKeys("250");
		driver.findElement(By.id("btnSubmit")).click();
		
		driver.switchTo().window(parent_window);
		//Thread.sleep(1000);
		
		WebElement profile = driver.findElement(By.xpath("//a[@data-toggle='dropdown']//span[text()='Ingenious Developer1']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(profile));
		act_obj.moveToElement(profile).build().perform();
		profile.click();
		//Thread.sleep(1000);
		
		WebElement signout_btn = driver.findElement(By.xpath("//a[contains(text(),'Sign out')]"));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait1.until(ExpectedConditions.elementToBeClickable(signout_btn));
		signout_btn.click();
		
		
		//login as teacher
				driver.findElement(By.id("email")).sendKeys(prop.getProperty("Username"));
				driver.findElement(By.id("password")).sendKeys(prop.getProperty("Password"));
				driver.findElement(By.xpath("//button[@type='submit']")).click();
				
				Thread.sleep(2000);		
				
		driver.findElement(By.xpath("//span[text()='Subject']")).click();
		driver.findElement(By.xpath("//a[text()=' My Subject']")).click();
		
		WebElement page_dropdown = driver.findElement(By.name("example1_length"));
		
		Select page_obj = new Select(page_dropdown);
		page_obj.selectByValue("25");
		
		Thread.sleep(1000);
		
		File src1= ts.getScreenshotAs(OutputType.FILE);
		
		File dest1 = new File("./Screenshots/Subject.png");
		
		FileHandler.copy(src1, dest1);
		
		WebElement profile1 = driver.findElement(By.xpath("//span[text()='Teacher 1fdsfhdf']"));
		
		act_obj.moveToElement(profile1).build().perform();
		profile1.click();
		driver.findElement(By.xpath("//a[text()='Sign out']")).click();
		
		
		driver.quit();
}
}