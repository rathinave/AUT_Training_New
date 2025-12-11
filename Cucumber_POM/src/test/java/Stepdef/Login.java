package Stepdef;

import static org.testng.Assert.assertEquals;

import POM.Login_POM;

import Utilites.Base_class;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login{
	
	Base_class bc = new Base_class();
    Login_POM lp = new Login_POM(bc.driver());
    
    @Given("Launch The Login Page")
    public void launch_the_login_page() {
    	lp.launch();
    }

    @When("User enter the name {string}")
    public void user_enter_the_name(String string) {
    	lp.enter_name(string);
	    
    }

    @When("User enter the password {string}")
    public void user_enter_the_password(String string) {
    	 lp.enter_pass(string);

    }

    @When("User click the login button")
    public void user_click_the_login_button() {
    	lp.click_btn();
        
    }

    @Then("The login page will redirect to home page")
    public void the_login_page_will_redirect_to_home_page() {
    	  assertEquals(true, lp.verify());
        
    }
    
}
