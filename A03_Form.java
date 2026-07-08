package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A03_Form {


static WebDriver driver;
	
	@BeforeClass
	public void A() {
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\lenovo\\Documents\\driver[1]\\driver\\msedgedriver.exe");
	      driver=new EdgeDriver();
		
      driver.get("https://demoqa.com/automation-practice-form");
      
		driver.manage().window().maximize();  
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	
	@Test(priority=0)
	public void Name() {
		
		WebElement firstname=driver.findElement(By.xpath("//input[@placeholder='First Name']"));
		firstname.sendKeys("Aman");

		WebElement lastname=driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
		lastname.sendKeys("Ansari");

	}
	
	@Test(priority=1)
	public void Email() {
		WebElement Email=driver.findElement(By.id("userEmail"));
		Email.sendKeys("xyz12321@gmail.com");
	}
	
	@Test(priority=2)
	public void gender() {
		WebElement male=driver.findElement(By.xpath("//label[@for='gender-radio-2']"));
		male.click();
	}
	
	@Test(priority=3)
	public void phone_no() {
		WebElement userNumber=driver.findElement(By.id("userNumber"));
		userNumber.sendKeys("2136454857");
	}
	
	@Test(priority=4)
	public void Date_of_brith() {
		
		WebElement dob=driver.findElement(By.id("dateOfBirthInput"));
		dob.click();
		
		WebElement selectmon=driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		selectmon.click();
		Select dropdown =new Select(selectmon);
		dropdown.selectByVisibleText("May");
	
		WebElement foption=  dropdown.getFirstSelectedOption();
		String selectedoption=foption.getText();
		System.out.println(selectedoption);		
		
		WebElement selectyear=driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));
		selectyear.click();
		Select dropdown1 =new Select(selectyear);
		dropdown1.selectByVisibleText("2004");
		
		WebElement selectday=driver.findElement(By.xpath("//div[@aria-label='Choose Saturday, May 8th, 2004']"));
		selectday.click();
	}
	
	@Test(priority=5)
	public void hobby() {
		
		WebElement sub1=driver.findElement(By.xpath("//input[@id='hobbies-checkbox-2']"));
		sub1.click();
	}

	
	@Test(priority=5)
	public void picture() {
		WebElement uploadpic=driver.findElement(By.xpath("//input[@id='uploadPicture']"));
		uploadpic.sendKeys("C:\\Users\\lenovo\\Pictures\\Camera Roll\\aman.jpg");
	}
	
	@Test(priority=6)
	public void address() {
		
		WebElement sub1=driver.findElement(By.xpath("//textarea[@placeholder=\"Current Address\"]"));
		sub1.sendKeys("gihroiughdfiughroiughfdouig");
		
	}
	
	@Test(priority=8)
	public void state() {
		
		WebElement sub1=driver.findElement(By.xpath("(//div[@class=\"css-1wy0on6\"]//descendant::div)[1]"));
		sub1.click();
		Select dropdown =new Select(sub1);
		dropdown.selectByVisibleText("Uttar Pradesh");
	}
	
	@Test(priority=9)
	public void city() {
		
		WebElement sub1=driver.findElement(By.xpath("(//div[@class=\"css-1wy0on6\"]//descendant::div)[2]"));
		sub1.click();
		Select dropdown =new Select(sub1);
		dropdown.selectByVisibleText("Lucknow");
	}
	
	@Test(priority=7)
	public void submit() {
		
		WebElement sub=driver.findElement(By.xpath("//button[@type='submit']"));
		sub.click();
		
			}
	
	@AfterClass
	public void close() {
		//driver.close();
	}
	
}
