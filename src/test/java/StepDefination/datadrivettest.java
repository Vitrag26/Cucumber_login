package StepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class datadrivettest {
	
	@Given("I want to write a step with {string}")
	public void i_want_to_write_a_step_with(String name) {
	System.out.println(name);
	}

	@When("I check for the {string} in step")
	public void i_check_for_the_in_step(String value) {
		System.out.println(value);
 
	}

	@Then("I verify the {string} in step")
	public void i_verify_the_in_step(String status) {
		System.out.println(status);

	}

}
