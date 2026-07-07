package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver d;
	
	//find web elements of login page
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	WebElement InvalidMessage;
	
	public Loginpage(WebDriver driver)
	{

		d=driver;
		PageFactory.initElements(d, this);
	}
	
	//Methods for operations
	public void setUserName(String name)
	{
		username.sendKeys(name);
	}

	public void setPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	
	public void clickLoginButton()
	{
		loginBtn.submit();
	}
	
	public String getInvalidText()
	{
		return (InvalidMessage.getText()); 
	}
	
}
