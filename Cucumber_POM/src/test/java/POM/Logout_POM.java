package POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Logout_POM {
	
	WebDriver dr;
    
	By btn = By.id("react-burger-menu-btn");
	By logout = By.id("logout_sidebar_link");
	By verify = By.className("login_logo");
	
	public Logout_POM(WebDriver dr)
	{
		this.dr = dr;
		PageFactory.initElements(dr,this);
	}
	
	public void side_btn()
	{
		dr.findElement(btn).click();
	}
	
	public void logout_op()
	{
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		dr.findElement(logout);
	}
	public boolean f()
	{
         return dr.findElement(verify).isDisplayed();
	}

}
