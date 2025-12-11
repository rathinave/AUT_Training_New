package Stepdef;

import static org.testng.Assert.assertEquals;


import org.openqa.selenium.By;

import Utilites.Common_Methods;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Logout extends Common_Methods {
	
	
	@When("User click the left side three line button")
	public void user_click_the_left_side_three_line_button() {
            dr.findElement(By.id("react-burger-menu-btn")).click();
	}
	@When("User click the logout option")
	public void user_click_the_logout_option() throws InterruptedException {
		  Thread.sleep(3000);
          dr.findElement(By.xpath("//div/div/div/nav/a[3]")).click();
	}
	@Then("The home page will redirect to login page")
	public void the_home_page_will_redirect_to_login_page() {
       boolean ac = dr.findElement(By.id("login-button")).isDisplayed();
       dr.quit();
       assertEquals(ac, true);
	}

}
