package Main_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Utilites.Common_Methods;

public class Demo extends Common_Methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	        Launch_Web("https://awesomeqa.com/ui/");
			dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			WebElement myaccount = dr.findElement(By.xpath("//div[@id='top-links']/ul/li[2]"));
			myaccount.click();
			
			WebElement login = dr.findElement(By.xpath("//div[@id='top-links']/ul/li[2]/ul/li[2]"));
			login.click();
			
			String title_login = dr.getTitle();
			Thread.sleep(2000);
			dr.navigate().back();
			Thread.sleep(2000);
			dr.navigate().forward();
			
		    WebElement email = dr.findElement(By.id("input-email"));
		    email.sendKeys("gunpark@gmail.com");
		    
		    Actions ac = new Actions(dr);
		    ac.keyDown(Keys.TAB).sendKeys("gun@1243").perform();
		    ac.keyDown(Keys.TAB).perform();
		    Thread.sleep(2000);
		    ac.keyDown(Keys.TAB).perform();
		    Thread.sleep(2000);
		    ac.keyDown(Keys.RETURN).perform();
		    
		    System.out.println(title_login);
		    
		    dr.quit();

	}

}
