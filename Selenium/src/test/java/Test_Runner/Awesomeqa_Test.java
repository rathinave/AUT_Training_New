package Test_Runner;

import static org.testng.Assert.assertEquals;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Functions.Awesomeqa;

public class Awesomeqa_Test {
	long ac_num;
	
	@BeforeClass
	public void Setup() throws InterruptedException
	{
		 ac_num = Awesomeqa.Scenario6();
		
	}
  @Test
  public void Test1() {
	  
	  long ex_num = 123456789;
	  System.out.println("Actual_No: "+ac_num+" "+"Expected_No: "+ex_num);
	  assertEquals(ac_num, ex_num,"Number are Equals");
	  
  }
}
