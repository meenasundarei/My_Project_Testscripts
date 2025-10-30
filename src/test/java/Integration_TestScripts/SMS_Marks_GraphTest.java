package Integration_TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SMS_Marks_GraphTest {
	
	@Test
	public void GraphTest() throws Exception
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
		
		driver.findElement(By.xpath("//span[text()='Exam']")).click();
		driver.findElement(By.xpath("//a[text()=' My Student Exam Marks']")).click();
		
		WebElement grade_dropdown = driver.findElement(By.id("grade"));
		Select grade_obj=new Select(grade_dropdown);
		grade_obj.selectByValue("12");
		
		WebElement exam_dropdown = driver.findElement(By.id("exam"));
		Select exam_obj = new Select(exam_dropdown);
		exam_obj.selectByValue("4");
		
		driver.findElement(By.id("btnSubmit")).click();
		
		driver.findElement(By.xpath("//td[@id='td1_23']//following-sibling::td//a[text()='View Exam Marks']")).click();
		
		driver.findElement(By.xpath("//input[@value='Pie Chart']")).click();
		String pie_chart = driver.findElement(By.id("pieChart")).getAttribute("id");
		if(pie_chart.equals("pieChart"))
		{
			System.out.println("Graph changed to pie chart");
		}
		
		driver.findElement(By.xpath("//input[@value='Doughnut Chart']")).click();
		String doughnut = driver.findElement(By.id("doughnutChart")).getAttribute("id");
		if(doughnut.equals("doughnutChart"))
		{
			System.out.println("Graph changed to doughnut");
		}
		
		driver.quit();
			
			
			
			
		
		
	}
}
