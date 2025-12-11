package Functions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Utilites.Common_Methods;

public class Jqueryui extends Common_Methods {
	
	public static String Scenario3() throws InterruptedException
	{
		Launch_Web("https://jqueryui.com/droppable/");
		
		
		WebElement fr = dr.findElement(By.xpath("//div[@id='content']/iframe"));
		dr.switchTo().frame(fr);
		Thread.sleep(1000);

		Actions ac = new Actions(dr);
		WebElement web1 = dr.findElement(By.xpath("//div[@id='draggable']"));
		WebElement web2 = dr.findElement(By.xpath("//div[@id='droppable']"));
		ac.dragAndDrop(web1, web2);
		ac.build().perform();
		Thread.sleep(1000);
		
		String actual = dr.findElement(By.xpath("//body[@style='cursor: auto;']//div[2]/p")).getText();
		Close_Web();
		return actual;
		
		
	}
	
	public static boolean[] Scenario4() throws InterruptedException
	{
		Launch_Web("https://jqueryui.com/checkboxradio/");
		
		WebElement fr = dr.findElement(By.xpath("//div[@id='content']/iframe"));
		dr.switchTo().frame(fr);
		Thread.sleep(1000);
		
		WebElement radio = dr.findElement(By.xpath("//div[@class='widget']/fieldset[1]/label[1]"));
		WebElement checkbox1 = dr.findElement(By.xpath("//div[@class='widget']/fieldset[2]/label[1]"));
		WebElement checkbox2 = dr.findElement(By.xpath("//div[@class='widget']/fieldset[2]/label[4]"));
		WebElement checkandlabel1 = dr.findElement(By.xpath("//div[@class='widget']/fieldset[3]/label[1]"));
	    
		radio.click();
		checkbox1.click();
		checkbox2.click();
		checkandlabel1.click();
		Thread.sleep(1000);
		
		boolean[] actual = new boolean[4];
		actual[0] = radio.isEnabled();
		actual[1] = checkbox1.isEnabled();
		actual[2] = checkbox2.isEnabled();
		actual[3] = checkandlabel1.isEnabled();
		Close_Web();
		return actual;
		
		
	
	}
	
	public static boolean Scenario5() throws InterruptedException

	{
           Launch_Web("https://jqueryui.com/");
           
           Thread.sleep(1000);
           
           Actions ac = new Actions(dr);
           
           WebElement menu = dr.findElement(By.xpath("//div[@class='constrain']/ul[2]/li[5]"));
           ac.moveToElement(menu).perform();
           
           if(menu.isDisplayed()) 
           {
	           List<WebElement> web_list = dr.findElements(By.xpath("//div[@class='constrain']/ul[2]/li[5]/ul/li"));
	           List<String> list = new ArrayList<String>();
	           for(WebElement we:web_list)
	           {
	        	   list.add(we.getText());
	           }
	           System.out.println(list);
	           if(list.contains("jQuery Team"))
	           {
	        	   WebElement w  =  dr.findElement(By.xpath("//div[@class='constrain']/ul[2]/li[5]/ul/li[3]"));
	        	   w.click();
	           }
	           else
	           {
	        	   System.out.println("Element is Not Present...!");
	           }
           }
           
           else
           {
        	   System.out.println("Not Displayed....!");
           }

           Thread.sleep(1000);
           
           boolean actual = dr.findElement(By.xpath("//div[@id='banner-secondary']")).isDisplayed();
           Close_Web();
           return actual;
	}

}
