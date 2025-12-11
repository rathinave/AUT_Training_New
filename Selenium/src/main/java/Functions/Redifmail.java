package Functions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import Utilites.Common_Methods;

public class Redifmail extends Common_Methods {
	
	public static String Scenario1() throws InterruptedException
	{
		Launch_Web("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(3000);
		
		dr.findElement(By.id("login1")).sendKeys("Demo123");
		dr.findElement(By.xpath("//button[@type='submit']")).click();
	    
		Alert a = dr.switchTo().alert();
		String actual = a.getText();
		Thread.sleep(1000);
		a.accept();	
		
		
		//Close_Web();
		return actual;
		
	}
	public static String Scenario2() throws InterruptedException
	{
		Launch_Web("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(3000);
		
		dr.findElement(By.id("login1")).sendKeys("Demo123");
		dr.findElement(By.xpath("//button[@type='submit']")).click();
	    
		Alert a = dr.switchTo().alert();
		Thread.sleep(1000);
		a.accept();
		
		
		dr.findElement(By.id("password")).sendKeys("demp12345");
		dr.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(1000);
		
		String actual = dr.findElement(By.xpath("//div[@class='link']")).getText();
		
		//Close_Web();
		return actual;
	}
	
}
