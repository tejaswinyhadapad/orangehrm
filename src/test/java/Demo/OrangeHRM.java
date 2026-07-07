package Demo;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class OrangeHRM {
	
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
	@Test (priority=1,enabled=false)
	public void doLoginWithInvalidCredentials() throws InterruptedException
	{
		//find username and enter invalid username "Admin12"
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin12");
        
		//Find password and enter invalid password
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin1234");
        
		//Login button
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		String message_expected ="Invalid credentials";
		String message_actual=driver.findElement(By.xpath("//p[@class=\"oxd-text oxd-text--p oxd-alert-content-text\"]")).getText();
        Assert.assertTrue(message_actual.contains(message_expected));
        Thread.sleep(1500);
	}
	
	
	@Test (priority=2)
	public  void loginTestWithValidCredentials() throws InterruptedException
	{
		//Find username and enter username "Admin"
		WebElement username=driver.findElement(By.xpath("//input[@placeholder='Username']"));
		username.clear();
		username.sendKeys("Admin");
		
		//Find password and enter password "admin123"
        WebElement password= driver.findElement(By.xpath("//input[@placeholder='Password']"));
        password.clear();
        password.sendKeys("admin123");
        
        //login button click
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        
        //Verify if the login was successful by checking the page title
        String pageTitle =driver.getTitle();
        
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
	@Test (priority=3)
	public void addemployee() throws InterruptedException
	{
		//Click on PIM from Menu
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		
		//Click on Add employee
		driver.findElement(By.xpath("//a[normalize-space()='Add Employee']")).click();
		Thread.sleep(2000);

		
		//Employee details
		// Add profile image
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\Priya\\Downloads\\download.jpg");
		Thread.sleep(5000);	
		
		//Enter first name
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Roopa");
		//Enter Middle name
		driver.findElement(By.xpath("//input[@placeholder='Middle Name']")).sendKeys("D");
		//Enter Last name
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Bella");
		
		/*//Create Login Details
		WebElement toggleCheckbox=driver.findElement(By.xpath("//span[@class='oxd-switch-input oxd-switch-input--active --label-right']"));
		if (!toggleCheckbox.isSelected()) {
		    toggleCheckbox.click();
		}
		
		//username
		driver.findElement(By.xpath("//body/div[@id='app']/div[@class='oxd-layout orangehrm-upgrade-layout']/div[@class='oxd-layout-container']/div[@class='oxd-layout-context']/div[@class='orangehrm-background-container']/div[@class='orangehrm-card-container']/form[@class='oxd-form']/div[@class='orangehrm-employee-container']/div[@class='orangehrm-employee-form']/div[@class='oxd-form-row']/div[1]/div[1]/div[1]/div[2]/input[1]")).sendKeys("Chitra");
		
		//password
		driver.findElement(By.xpath("//div[@class='oxd-grid-item oxd-grid-item--gutters user-password-cell']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@type='password']")).sendKeys("Chitra123");
		
		//reneter password
		driver.findElement(By.xpath("//div[@class='oxd-grid-item oxd-grid-item--gutters']//div[@class='oxd-input-group oxd-input-field-bottom-space']//div//input[@type='password']")).sendKeys("Chitra123");
		*/
		
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();
		
		String confirmationMessage = driver.findElement(By.xpath("//h6[normalize-space()='Personal Details']")).getText();


		if (confirmationMessage.contains("Personal Details")) {
			System.out.println("Employee added successfully!");
		} else {
			System.out.println("Failed to add employee!");
		}
		
		Assert.assertEquals("Personal Details",confirmationMessage);
		
	}
	
	@Test (priority=4)
	public void searchemployeebyname() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
		Thread.sleep(2000);

		driver.findElements(By.tagName("input")).get(1).sendKeys("Charulatha");
		
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
		
		WebElement recordElement= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span']"));
		String actualMessage=recordElement.getText();
		String expectedMessage="Records Found";
		Assert.assertTrue(actualMessage.contains(expectedMessage));
		
	}
	
	@Test(priority = 5,enabled=false)
	public void serachemployeebyid() throws InterruptedException
	{
		
		String empId="09557";
		String message_actual="";
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
		Thread.sleep(2000);
		//driver.findElements(By.tagName("input")).get(1).sendKeys("Sara");
        driver.findElement(By.xpath("(//input[@placeholder='Type for hints...'])[1]")).sendKeys("Emily");
		//driver.findElements(By.tagName("input")).get(2).sendKeys(empId);
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys(empId);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
		Thread.sleep(2000);
		
		JavascriptExecutor executor =(JavascriptExecutor) driver;
		executor.executeScript("window.scrollBy(0,"+500 +")");

		List <WebElement> rows=driver.findElements(By.xpath("//div[@role='row']"));
	
		if(rows.size()>1)
		{
			message_actual=driver.findElement(By.xpath("((//div[@role='row'])[2]/div[@role='cell'])[2]")).getText();
		}
		
		Assert.assertEquals(message_actual, empId, "The Employee ID in the table did not match the search criteria.");
	}
	
	@Test (priority=6)
	public void fileUpload() throws InterruptedException, IOException
	{
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item']")).click();
		driver.findElement(By.partialLinkText("Data Impo")).click();
		driver.findElement(By.xpath("//div[@class='oxd-file-button']")).click();
	    Thread.sleep(5000);

		Runtime.getRuntime().exec("C://Workspace//orangehrm//fileupload.exe");
	    Thread.sleep(5000);
	    driver.findElement(By.xpath("//button[normalize-space()='Upload']")).click();
	}
	
	@Test (priority=7)
	public void deleteEmployee() throws InterruptedException
 	{
		//Click on PIM from Menu
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();

		driver.findElements(By.tagName("input")).get(1).sendKeys("Pooja");
		
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

		
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-trash']")).click();
		
		Thread.sleep(5000);

		driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete']")).click();
		
		Thread.sleep(5000);

		String msg=driver.findElement(By.xpath("//span[normalize-space()='No Records Found']")).getText();
		Assert.assertEquals(msg,"No Records Found");
		

				
 	}
	
	
	@Test (priority =8)
	public void listingEmployee()
	{
        driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
	
		List<WebElement> totalLinksElements=driver.findElements(By.xpath("//ul[@class='oxd-pagination__ul']//li"));
		int totalLinks = totalLinksElements.size();
		
		for(int i=0;i<totalLinks;i++)
		{
			try
			{
				String currentLinkText=totalLinksElements.get(i).getText();

				int page= Integer.parseInt(currentLinkText);
				System.out.println("Page:" + page);
				totalLinksElements.get(i).click();
				Thread.sleep(2000);
				 List <WebElement> emp_list=driver.findElements(By.xpath("//div[@class='oxd-table-card']//div//div[4]"));
				 
				 for(int j=0;j<emp_list.size();j++)
				 {
					 String lastname=emp_list.get(j).getText();
					 System.out.println(lastname);
					 
				 }
	
				
			}
			catch(Exception e)
			{
				System.out.println("Not a number");
			}
		}
		
		
	
	
	}
	
	public void logOut() throws InterruptedException 
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		//driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		List <WebElement> elementlist=driver.findElements(By.xpath("//a[@class=\"oxd-userdropdown-link\"] "));
//		for(int i=0;i<elementlist.size();i++)
//		{
//			Thread.sleep(1000);
//			System.out.println(i + ":" + elementlist.get(i).getText());
//		}
		elementlist.get(3).click();
	}
 
	@AfterTest
	public void tearDown() throws InterruptedException
	{
		logOut();
        Thread.sleep(5000);//wait for 5 sec before quit
		driver.close();
		driver.quit();
		
	}
	
	

}
