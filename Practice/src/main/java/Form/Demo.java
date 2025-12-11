package Form;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr = new EdgeDriver();
		dr.manage().window().maximize();
		dr.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		
		dr.findElement(By.id("name")).sendKeys("Gun Park");

	}

}
