package Stepdef;

import static org.testng.Assert.assertEquals;

import POM.Logout_POM;
import Utilites.Base_class;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Logout {
	
	Base_class bc = new Base_class();
	Logout_POM lop = new Logout_POM(bc.driver());
	
	@When("User click the left side three line button")
	public void user_click_the_left_side_three_line_button() {
		lop.side_btn();
	}
	
	
	@When("User click the logout option")
	public void user_click_the_logout_option() {
	    lop.logout_op();
	}
	
	@Then("The home page will redirect to login page")
	public void the_home_page_will_redirect_to_login_page() {
	   
	   assertEquals(lop.f(), true);
	}
	
}
