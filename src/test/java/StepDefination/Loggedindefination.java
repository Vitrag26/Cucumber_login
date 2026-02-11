package StepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loggedindefination {
	WebDriver driver;

	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}
	@After
	public void tear()
	{
		driver.quit();
	}
	
	
	@Given("Application Up and running")
	public void application_up_and_running() {
		
		
		driver.get("https://freelance-learn-automation.vercel.app/login");
	    
	}


	@When("user enter username as {string} and password as {string}")
	public void user_enter_username_as_and_password_as(String username, String password) {
		
		driver.findElement(By.id("email1")).sendKeys(username);
		driver.findElement(By.id("password1")).sendKeys(password);
	  
	}
	
	@When("user click on submit button")
	public void user_click_on_submit_button() {
		driver.findElement(By.className("submit-btn")).click();
		
										

	}


	@Then("user able to see dasbboard")
	public void user_able_to_see_dasbboard() {
		
		driver.findElement(By.className("submit_btn")).click();

	    
	}
	



}
