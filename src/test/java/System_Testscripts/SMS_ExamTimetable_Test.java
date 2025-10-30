package System_Testscripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SMS_ExamTimetable_Test {
	
	@Test
	public void ExamTest() throws Exception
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
	
	driver.findElement(By.xpath("//span[text()='Exam']")).click();
	driver.findElement(By.xpath("//a[text()='Create Exam']")).click();
	
	String parent_window=driver.getWindowHandle();
	driver.findElement(By.xpath("//div[@class='box-header']//a[@data-toggle='modal']")).click();
	String child_window = driver.getWindowHandle();
	driver.switchTo().window(child_window);
	driver.findElement(By.id("name")).sendKeys("ClassTest1");
	driver.findElement(By.id("btnSubmit")).click();
	
	driver.switchTo().window(parent_window);
	
	Thread.sleep(1000);
	driver.findElement(By.xpath("//span[text()='Exam']")).click();
	driver.findElement(By.xpath("//a[text()=' Exam Timetable']")).click();
	
	WebElement grade_dropdown = driver.findElement(By.id("grade"));
	Select grade_obj=new Select(grade_dropdown);
	grade_obj.selectByValue("11");
	
	WebElement exam_dropdown = driver.findElement(By.id("exam"));
	Select exam_obj = new Select(exam_dropdown);
	exam_obj.selectByVisibleText("ClassTest1");
	driver.findElement(By.xpath("//button[text()='Next']")).click();
	driver.findElement(By.xpath("//a[text()='Add ']")).click();
	
	String child = driver.getWindowHandle();
	driver.switchTo().window(child);
	
	WebElement day_dropdown = driver.findElement(By.id("day"));
	Select day_select_obj = new Select(day_dropdown);
	day_select_obj.selectByValue("Tuesday");
	
	WebElement subject_dropdown = driver.findElement(By.id("subject"));
	Select subject_select_obj = new Select(subject_dropdown);
	subject_select_obj.selectByValue("15");
	
	WebElement classroom_dropdown = driver.findElement(By.id("classroom"));
	Select classroom_select_obj = new Select(classroom_dropdown);
	classroom_select_obj.selectByValue("18");
	
	
	driver.findElement(By.id("start_time")).sendKeys("11.00");
	driver.findElement(By.id("end_time")).sendKeys("12.00");
	
	driver.findElement(By.id("btnSubmit")).click();
	
	driver.switchTo().window(parent_window);
	
	//Thread.sleep(1000);
	
	Actions act_obj = new Actions(driver);
	
	WebElement profile = driver.findElement(By.xpath("//a[@data-toggle='dropdown']//span[text()='Ingenious Developer1']"));
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(profile));
	act_obj.moveToElement(profile).build().perform();
	profile.click();
	 WebElement signout_btn = driver.findElement(By.xpath("//a[contains(text(),'Sign out')]"));
	 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait1.until(ExpectedConditions.elementToBeClickable(signout_btn));
		signout_btn.click();
	
	
	//login as teacher
			driver.findElement(By.id("email")).sendKeys(prop.getProperty("Username"));
			driver.findElement(By.id("password")).sendKeys(prop.getProperty("Password"));
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			Thread.sleep(5000);		
			
	driver.findElement(By.xpath("//span[text()='Exam']")).click();
	driver.findElement(By.xpath("//a[text()='Exam Timetable']")).click();
	WebElement grade_dropdownbox1 = driver.findElement(By.id("grade"));
	Select grade_obj1 = new Select(grade_dropdownbox1);
	grade_obj1.selectByValue("11");
	Thread.sleep(1000);
	WebElement exam_dropdown1 = driver.findElement(By.name("exam"));
	Select exam_obj1 = new Select(exam_dropdown1);
	exam_obj1.selectByValue("11");
	driver.findElement(By.xpath("//button[text()='Next']")).click();
	
	Thread.sleep(3000);
	
	TakesScreenshot ts = (TakesScreenshot) driver;
	
	File src = ts.getScreenshotAs(OutputType.FILE);
	
	File dest = new File("./Screenshots/ExamTimetable.png");
	
	FileHandler.copy(src, dest);
	
	
	WebElement profile1 = driver.findElement(By.xpath("//span[text()='Teacher 1fdsfhdf']"));
	
	act_obj.moveToElement(profile1).build().perform();
	profile1.click();
	driver.findElement(By.xpath("//a[text()='Sign out']")).click();
	
	driver.quit();
}
}
