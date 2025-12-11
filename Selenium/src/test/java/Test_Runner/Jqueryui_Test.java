package Test_Runner;
import org.testng.annotations.Test;
import Functions.Jqueryui;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.BeforeClass;

public class Jqueryui_Test {
	
	  String actual_Test1;
	  boolean[] actual_Test2;
	  boolean actual_Test3;
	
	
	  @BeforeClass
	  public void beforeClass() throws InterruptedException {
		  actual_Test1 = Jqueryui.Scenario3();
		  Thread.sleep(1000);
		  
		  actual_Test2 = Jqueryui.Scenario4();
		  Thread.sleep(1000);
		  
		  actual_Test3 = Jqueryui.Scenario5();
	  }
	  
	  @Test
	  public void Test1() {
		  String exp = "Dropped!";
		  assertEquals(actual_Test1, exp);
	  }
	  
	  @Test
	  public void Test2()
	  {
		  assertEquals(actual_Test2[1], true);
	  }
	  
	  @Test
	  public void Test3()
	  {
		  assertEquals(actual_Test3, true);
	  }
    

}
