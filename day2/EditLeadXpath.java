package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class EditLeadXpath {

	public static void main(String[] args) {
		
		ChromeOptions options=new ChromeOptions();
		options.addArguments("guest");
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.get("http://leaftaps.com/opentaps/control/main");
		driver.manage().window().maximize();
		
		//title of the page
		String title = driver.getTitle();
		System.out.println(title);
		
			    //enter the username
				driver.findElement(By.id("username")).sendKeys("demosalesmanager");
				//enter the password
				driver.findElement(By.id("password")).sendKeys("crmsfa");
				//click on login
				driver.findElement(By.className("decorativeSubmit")).click();
				//click crmsfa
				driver.findElement(By.partialLinkText("CRM")).click();
				//click leads
				driver.findElement(By.linkText("Leads")).click();
				//createlead
				driver.findElement(By.linkText("Create Lead")).click();
				//company name
				driver.findElement(By.xpath("//input[@id='createLeadForm_companyName']")).sendKeys("TestLeaf");
				//enter the first name
				driver.findElement(By.xpath("//input[@id='createLeadForm_firstName']")).sendKeys("Shruthi");
				//enter the last name
				driver.findElement(By.xpath("//input[@id='createLeadForm_lastName']")).sendKeys("M");
				//enter the first name(local)
				driver.findElement(By.xpath("//input[@id='createLeadForm_firstNameLocal']")).sendKeys("ShruShri");
				//enter the department field
				driver.findElement(By.id("createLeadForm_departmentName")).sendKeys("Testleaf team");
				//enter the description field
				driver.findElement(By.id("createLeadForm_description")).sendKeys("First Xpath assignment");
				//enter the email address
				driver.findElement(By.id("createLeadForm_primaryEmail")).sendKeys("shruthisri123@gmail.com");
				//select state
				WebElement state=driver.findElement(By.id("createLeadForm_generalStateProvinceGeoId"));
				Select select=new Select(state);
				select.selectByVisibleText("New York");
				//click create button
				driver.findElement(By.name("submitButton")).click();
				//click on the edit button
				driver.findElement(By.linkText("Edit")).click();
				//clear the description field
				driver.findElement(By.id("updateLeadForm_description")).clear();
				//fill the important note field
				driver.findElement(By.xpath("//textarea[@id='updateLeadForm_importantNote']")).sendKeys("This is an Important Field");
				//click the update
				driver.findElement((By.className("smallSubmit"))).click();				
				
	}

}
