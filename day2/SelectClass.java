	package week2.day2;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	
	public class SelectClass {
	
		public static void main(String[] args) {
	
			ChromeDriver driver=new ChromeDriver();
			driver.get(" https://en-gb.facebook.com/");
			
			driver.manage().window().maximize();
			//title
			String title=driver.getTitle();
			System.out.println(title);
			
			//create account click
			driver.findElement(By.linkText("Create new account")).click();
			//enter first name
			driver.findElement(By.name("firstname")).sendKeys("Shruthi");
			//enter surname
			driver.findElement(By.name("lastname")).sendKeys("M");
			//mobile number
			driver.findElement(By.name("reg_email__")).sendKeys("5432167890");
		    //new password
			driver.findElement(By.id("password_step_input")).sendKeys("Facebook@123");
		    //select DD for DOB
			WebElement dob=driver.findElement(By.id("day"));
			Select dobDD=new Select(dob);
			dobDD.selectByVisibleText("7");
			//select DD for month
			WebElement month=driver.findElement(By.id("month"));
			Select monthDD=new Select(month);
			monthDD.selectByIndex(6);
			//select DD for year
			WebElement year=driver.findElement(By.id("year"));
			Select yearDD=new Select(year);
			yearDD.selectByValue("2022");
			//select the radio button
			driver.findElement(By.xpath("//label[text()='Female']")).click();
			//click signup
			driver.findElement(By.name("websubmit")).click();
	
	}
	}