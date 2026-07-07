package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import PageObjects.Dashboardpage;
import PageObjects.Loginpage;

public class Logintest {
	
	public String baseURL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	public WebDriver driver;
	@BeforeTest
	public void setup()
	{
		// 1. Create ChromeOptions
				ChromeOptions options = new ChromeOptions();
				
				// 2. Add the magic one-liner!
				options.addArguments("--incognito");
				
		System.out.println("Before Test executed");
		
		driver=new ChromeDriver(options);
		
		//maximise windows
		driver.manage().window().maximize();
		
		//open url
		driver.get(baseURL);
		
		//timer i have kept as 60 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	}
	
	
	@Test (priority=1,enabled=true)
	public void doLoginWithInvalidCredentials() throws InterruptedException
	{
		Loginpage pg=new Loginpage(driver);
		
		//enter username
		pg.setUserName("Admin");
		
		//enter password
		pg.setPassword("a123");
		
		//click on login button
		pg.clickLoginButton();
		
		
		String message_expected ="Invalid credentials";
		String message_actual=pg.getInvalidText();
        Assert.assertTrue(message_actual.contains(message_expected));
        Thread.sleep(1500);
	}
	
	@Test (priority=2)
	public  void loginTestWithValidCredentials() throws InterruptedException
	{
        Loginpage pg=new Loginpage(driver);
        Dashboardpage dbp=new Dashboardpage(driver);
		
		//enter username
		pg.setUserName("Admin");
		
		//enter password
		pg.setPassword("admin123");
		
		//click on login button
		pg.clickLoginButton();
		
        
        //Verify if the login was successful by checking the page title
        String pageTitle =dbp.getPageTitle();
        
        /*if(pageTitle.equals("OrangeHRM"))
        {
        	System.out.println("Login successfully");
        }
        else
        {
        	System.out.println("Login failed");
        }
        */
        
        Thread.sleep(2000);
        Assert.assertEquals("OrangeHRM", pageTitle);
        
	}
	
	@AfterTest
	public void tearDown() throws InterruptedException
	{
		//logOut();
        Thread.sleep(5000);//wait for 5 sec before quit
		driver.close();
		driver.quit();
		
	}

}
