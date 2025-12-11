package Test_Runner;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.RESTASSURED.Rest_Assured.RestAssured_Class;

public class NewTest {
	
	
  @Test(priority = 1)
  public void Get_Test() {
	  int actual = RestAssured_Class.Get();
	  assertEquals(actual, 200);
  }
  
  @Test(priority = 2)
  public void Post_Test()
  {
	  int actual = RestAssured_Class.Post();
	  assertEquals(actual, 201);
  }
  
  @Test(priority = 3)
  public void Delete_Test()
  {
	  int actual  = RestAssured_Class.Delete();
	  assertEquals(actual, 204);
  }
  
}
