package Functions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utilites.Common_Methods;

public class Awesomeqa extends Common_Methods{
	
	public static long Scenario6() throws InterruptedException
	{
		Launch_Web("https://awesomeqa.com/ui/");
		Thread.sleep(2000);
		WebElement we = dr.findElement(By.xpath("//div[@id='top-links']/ul/li[1]"));
		System.out.println(we.getText());
		long num = Long.parseLong(we.getText());
		Close_Web();
		return num;
		
	}

}
