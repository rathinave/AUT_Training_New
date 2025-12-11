package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_POM {
	
	WebDriver dr;
	
	@FindBy(id="user-name")
	static WebElement name;
	
	@FindBy(id="password")
	static WebElement pass;
	
	@FindBy(id="login-button")
	static WebElement btn;
	
	@FindBy(className ="app_logo")
	static WebElement f;
	
	public Login_POM(WebDriver dr)
	{
		this.dr = dr;
		PageFactory.initElements(dr,this);
	}
	
	
	public void launch()
	{
		dr.get("https://www.saucedemo.com/");
		dr.manage().window().maximize();
	}
	public void enter_name(String s)
	{
		name.sendKeys(s);
	}
	
	public void enter_pass(String p)
	{
		pass.sendKeys(p);
	}
	
	public void click_btn()
	{
		btn.click();
	}
	 public boolean verify()
	 {
		 return f.isDisplayed();
	 }

}
