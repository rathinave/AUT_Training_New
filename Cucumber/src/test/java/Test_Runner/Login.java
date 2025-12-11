package Test_Runner;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Utilites.Common_Methods;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends Common_Methods {
	
	@Given("Launch The Login Page")
	public void launch_the_login_page() {
		 Launch_Web("https://www.saucedemo.com/");
	}
	@When("User enter the name")
	public void user_enter_the_name() {
		dr.findElement(By.id("user-name")).sendKeys("standard_user");
	}
	@When("User enter the password")
	public void user_enter_the_password() {
		 dr.findElement(By.id("password")).sendKeys("secret_sauce");
	}
	@When("User click the login button")
	public void user_click_the_login_button() {
		dr.findElement(By.id("login-button")).click();
	}
	@Then("The login page will redirect to home page")
	public void the_login_page_will_redirect_to_home_page() {
		WebElement we = dr.findElement(By.xpath("//div[@class='app_logo']"));
        assertEquals(we.isDisplayed(), true);
	}

}
