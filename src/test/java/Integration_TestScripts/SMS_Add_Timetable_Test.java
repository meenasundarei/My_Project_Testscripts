package Integration_TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SMS_Add_Timetable_Test {
	
	@Test
	public void Add_TimetableTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[contains(text(),'Timetable')]")).click();
		driver.findElement(By.xpath("//a[contains(text(),' My Timetable')]")).click();
		
		String parent_window = driver.getWindowHandle();
		driver.findElement(By.xpath("//div[@class='box-header']/a[contains(text(),'Add')]")).click();
		
		Set<String> Add_childWindow = driver.getWindowHandles();
		
		for(String options: Add_childWindow)
		{
			driver.switchTo().window(options);
			
		}
		
		WebElement day_dropdown = driver.findElement(By.id("day"));
		Select day_select_obj = new Select(day_dropdown);
		day_select_obj.selectByValue("Tuesday");
		
		WebElement grade_dropdown = driver.findElement(By.id("grade"));
		Select grade_select_obj = new Select(grade_dropdown);
		grade_select_obj.selectByValue("11");
		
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
		
		Thread.sleep(1000);
		
		
		WebElement act_timetable = driver.findElement(By.xpath("//tr[@id='11.00_12.00']//td[3]"));
		String content = act_timetable.getText();
		System.out.println(content);
		
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		

	}
}
