package Test_Runner;

import org.testng.annotations.Test;

import Functions.Redifmail;
import Utilites.Common_Methods;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static org.testng.Assert.assertEquals;


public class Redifmail_Test {
	
	String actual_Test1;
	String actual_Test2;
	
	
	  @BeforeClass
	  public void beforeClass() throws InterruptedException {
		   actual_Test1 = Redifmail.Scenario1();
		   Thread.sleep(2000);
		   actual_Test2 = Redifmail.Scenario2();
		  
	  }
	  
	  @Test
	  public void Test1() {
		  String exp = "Please enter your password";
		  assertEquals(exp, actual_Test1);
	  }
	  
	  @Test
	  public void Test2()
	  {
		  String exp = "Back to Login";
		  assertEquals(exp, actual_Test2);
	  }
	  
	  @AfterClass
	  public void close()
	  {
		  Common_Methods.Close_Web();
	  }

}
