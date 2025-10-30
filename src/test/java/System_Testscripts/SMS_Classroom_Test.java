package System_Testscripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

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

public class SMS_Classroom_Test {

	@Test
	public void ClassroomTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[text()='Classroom']")).click();
		driver.findElement(By.id("name")).sendKeys("ClassZ");
		driver.findElement(By.id("student_count")).sendKeys("30");
		driver.findElement(By.id("btnSubmit")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Grade']")).click();
		driver.findElement(By.id("name")).sendKeys("Grade12");
		driver.findElement(By.id("admission_fee")).sendKeys("500");
		driver.findElement(By.id("hall_charge")).sendKeys("100");
		String prnt=driver.getWindowHandle();
		driver.findElement(By.id("btnSubmit")).click();
		String chld = driver.getWindowHandle();
		driver.switchTo().window(chld);
		
		driver.findElement(By.id("mark_range_text_1")).sendKeys("85");
		driver.findElement(By.id("mark_grade_text_1")).sendKeys("A");
		driver.findElement(By.id("btnSubmit1")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().window(prnt);
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[text()='Subject Routing']")).click();
		driver.findElement(By.xpath("//a[@data-id='1']")).click();
		
		WebElement grade_dropdown = driver.findElement(By.id("grade"));
		Select grade_obj = new Select(grade_dropdown);
		grade_obj.selectByVisibleText("Grade12");
		
		WebElement subj_dropdown = driver.findElement(By.id("subject"));
		Select subj_obj = new Select(subj_dropdown);
		subj_obj.selectByValue("21");
		
		WebElement teacher_dropdown = driver.findElement(By.id("teacher"));
		Select teacher_obj = new Select(teacher_dropdown);
		teacher_obj.selectByValue("10");
		
		driver.findElement(By.id("fee")).sendKeys("400");
		driver.findElement(By.id("btnSubmit")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text()='Timetable']")).click();
		WebElement grade_dropdown1 = driver.findElement(By.id("grade"));
		Select grade_obj1 = new Select(grade_dropdown1);
		grade_obj1.selectByVisibleText("Grade12");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		String parent_window = driver.getWindowHandle();
		driver.findElement(By.xpath("//div[@class='box-header']//a[text()='Add ']")).click();
		String child_window = driver.getWindowHandle();
		driver.switchTo().window(child_window);
		
		WebElement day_dd = driver.findElement(By.id("day"));
		Select day_obj = new Select(day_dd);
		day_obj.selectByValue("Monday");
		
		WebElement subj_dd = driver.findElement(By.id("subject"));
		Select subj_obj1 = new Select(subj_dd);
		subj_obj1.selectByVisibleText("Subject7");
		
		WebElement teacher_dd = driver.findElement(By.id("teacher"));
		Select teacher_obj1 = new Select(teacher_dd);
		teacher_obj1.selectByVisibleText("Teacher 1fdsfhdf");
		
		WebElement classroom_dd = driver.findElement(By.id("classroom"));
		Select classroom_obj = new Select(classroom_dd);
		classroom_obj.selectByVisibleText("ClassZ");
		
		driver.findElement(By.id("start_time")).sendKeys("1.00");
		driver.findElement(By.id("end_time")).sendKeys("2.00");
		driver.findElement(By.id("btnSubmit")).click();
		driver.switchTo().window(parent_window);
		
		Actions act_obj = new Actions(driver);
		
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
				
				driver.findElement(By.xpath("//span[text()='Timetable']")).click();
				driver.findElement(By.xpath("//a[text()=' My Timetable']")).click();
				
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);
				File dest = new File("./Screenshots/Timetable.png");
				FileHandler.copy(src, dest);
				
				WebElement profile1 = driver.findElement(By.xpath("//span[text()='Teacher 1fdsfhdf']"));
				
				act_obj.moveToElement(profile1).build().perform();
				profile1.click();
				driver.findElement(By.xpath("//a[text()='Sign out']")).click();
				
				driver.quit();	
}
}