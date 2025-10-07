package stepDefinitions;

import java.util.List;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.But;

public class MainSteps {

	@Given("The website is launched")
	public void launch_website() {
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("Background 1");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Given("The user is on the homepage")
	public void the_user_is_on_the_homepage() {
		// Write code here that turns the phrase above into concrete actions
//	        System.out.println("----------------------------------------------------------------------------------");
		System.out.println("Background 2");
//			System.out.println("----------------------------------------------------------------------------------");
	}

	@When("The user navigates to the login page")
	public void the_user_navigates_to_the_login_page() {
		// Write code here that turns the phrase above into concrete actions
//	        System.out.println("----------------------------------------------------------------------------------");
		System.out.println("Background 3");
//			System.out.println("----------------------------------------------------------------------------------");
	}

	@Then("The login page should be displayed")
	public void the_login_page_should_be_displayed() {
		// Write code here that turns the phrase above into concrete actions
//	        System.out.println("----------------------------------------------------------------------------------");
		System.out.println("Background 4");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_am_on_the_login_page()");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Given("I am on the signup page")
	public void i_am_on_the_signup_page() {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_am_on_the_signup_page()");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@When("I enter valid username and password")
	public void i_enter_valid_username_and_password() {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_enter_valid_username_and_password()");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@When("I click the login button")
	public void i_click_the_login_button() {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_click_the_login_button()");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Then("I should be redirected to the dashboard")
	public void i_should_be_redirected_to_the_dashboard() {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_should_be_redirected_to_the_dashboard()");
//		System.out.println("----------------------------------------------------------------------------------");
	}

//	@When("I enter username {string} and password {string}")
//	public void i_enter_username_and_password(String username, String password) {
//		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
//		System.out.println("i_enter_username_and_password() - username: " + username + ", password: " + password);
//		System.out.println("----------------------------------------------------------------------------------");
//	}
//
//	@When("I enter username {string} and password {int}")
//	public void i_enter_username_and_password(String string, int int1) {
//		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
//		System.out.println("i_enter_username_and_password() - username: " + string + ", password: " + int1);
//		System.out.println("----------------------------------------------------------------------------------");
//	}

	// regex should use ^ and $ to indicate start and end of the line and (.+) to
	// indicate any parameter
	// avoid using {.+} as it will not work and throw an error
	@When("^I enter username (.+) and password (.+)$")
	public void i_enter_username_and_password_regex(String string1, String string2) {
		// Write code here that turns the phrase above into concrete actions
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("i_enter_username_and_password() - username: " + string1 + ", password: " + string2);
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@When("I enter the following details")
	public void i_enter_the_following_details(List<String> data) {
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println(data.get(1));
		System.out.println(data.get(0));
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@When("I click the signup button")
	public void i_click_the_signup_button() {
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("I click the signup button");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Then("I should see a confirmation message")
	public void i_should_see_a_confirmation_message() {
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("I should see a confirmation message");
//		System.out.println("----------------------------------------------------------------------------------");
	}

	@Then("I should be redirected to the login page")
	public void i_should_be_redirected_to_the_login_page() {
//		System.out.println("----------------------------------------------------------------------------------");
		System.out.println("I should be redirected to the login page");
//		System.out.println("----------------------------------------------------------------------------------");
	}
}
