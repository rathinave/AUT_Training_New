package Utilites;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Common_Methods {
	
	public static WebDriver dr ;
    public void Launch_Web(String URL)
    {
    	dr  = new EdgeDriver();
    	dr.get(URL);
    	dr.manage().window().maximize();
    }

}
