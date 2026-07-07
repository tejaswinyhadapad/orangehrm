package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Dashboardpage {
	
	WebDriver d;
	public Dashboardpage(WebDriver driver)
	{
		d=driver;
		PageFactory.initElements(d, this);
	}
	
	public String getPageTitle()
	{
		return(d.getTitle());
	}
	
	

}
