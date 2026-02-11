package StepDefination;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTablestepdefination {
	@Given("Application is up and running for data")
	public void application_is_up_and_running_for_data() {
	    System.out.println("application is up and running");
	}

	@When("when user select the following boxex:")
	public void when_user_select_the_following_boxex(io.cucumber.datatable.DataTable dataTable) {
		
	List<String> values=dataTable.asList();
    System.out.println("values from datatable"+values.get(0));
    System.out.println("values from datatable"+values.get(1));
    System.out.println("values from datatable"+values.get(2));
    

	  	}

	@Then("check all chekboxrs selected")
	public void check_all_chekboxrs_selected() {
		
	    System.out.println("User is able to all check box");

	  	}
}
