package Utilites;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Common_Methods {
	
	public  static WebDriver dr;
	public static void Launch_Web(String url)
	{
		dr  = new ChromeDriver();
		dr.get(url);
		dr.manage().window().maximize();
	}
	
	public static void Close_Web()
	{
		if(dr != null)
		dr.quit();
		dr = null;
		
	}

}
