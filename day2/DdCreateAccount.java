package week2.day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DdCreateAccount {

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
				//click account
				driver.findElement(By.linkText("Accounts")).click();
				//create account
				driver.findElement(By.linkText("Create Account")).click();
				//enter a account name
				driver.findElement(By.id("accountName")).sendKeys("Shruthi M");
				//enter description
				driver.findElement(By.name("description")).sendKeys("Selenium Automation Tester");
				//using industry DD
				WebElement industryDD=driver.findElement(By.name("industryEnumId"));
				Select select=new Select(industryDD);
				select.selectByIndex(3);
				//using ownershipDD
				WebElement ownershipDD=driver.findElement(By.name("ownershipEnumId"));
				Select select1=new Select(ownershipDD);
				select1.selectByVisibleText("S-Corporation");
				//using sourceDD
				WebElement sourceDD=driver.findElement(By.id("dataSourceId"));
				Select select2=new Select(sourceDD);
				select2.selectByValue("LEAD_EMPLOYEE");
				//using marketing compaign
				WebElement marketingCompaignDD=driver.findElement(By.id("marketingCampaignId"));
				Select select3=new Select(marketingCompaignDD);
				select3.selectByIndex(6);
				//using state/province DD
				WebElement stateProvinceDD=driver.findElement(By.id("generalStateProvinceGeoId"));
				Select select4=new Select(stateProvinceDD);
				select4.selectByValue("TX");
				//create account
				driver.findElement(By.className("smallSubmit")).click();
				
				driver.close();	

	}

}
