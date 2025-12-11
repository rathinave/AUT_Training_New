package Utilites;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Base_class {
	
	  public static WebDriver dr;
	  public WebDriver driver()
	  {
		  if(dr == null)
			  return new EdgeDriver();
		  return dr;
	  }
	

}
