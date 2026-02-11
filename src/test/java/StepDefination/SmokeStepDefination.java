package StepDefination;

import static org.junit.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SmokeStepDefination {
	
	int socialmediacount;
	
	WebDriver driver;

	
	@Given("Application is up and running for test")
	public void application_is_up_and_running_for_test() {
		driver=new ChromeDriver(); driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  driver.get("https://freelance-learn-automation.vercel.app/login");
	}
	
	/*
	 * @Given("Application Up and running") public void application_up_and_running()
	 * {
	 * 
	 * driver=new ChromeDriver(); driver.manage().window().maximize();
	 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 * 
	 * driver.get("https://freelance-learn-automation.vercel.app/login");
	 * 
	 * }
	 */
	@When("see the social media connection")
	public void see_the_social_media_connection() {
		
		socialmediacount=driver.findElements(By.xpath("//div[@class='social']//a")).size();
		

	}

	@Then("number of social media icon should be {int}")
	public void number_of_social_media_icon_should_be(Integer count) {
		
		assertEquals(count.intValue(), socialmediacount);
	   
		
	}


}
