package stepDefinitions;

import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.EnterDetailsPage;
import utils.JsonReader;
import utils.TestContextSetup;

public class EnterDetailsStepDefinitions {
	
	public WebDriver driver;
	public EnterDetailsPage enterDetailsPage;
	public TestContextSetup testContextSetup;
	
	public EnterDetailsStepDefinitions(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
    	this.enterDetailsPage=testContextSetup.pageObjectManager.getEnterDetailsPage();
	}
	
	@Given("user is on the angular practise page")
	public void user_is_on_the_angular_practise_page() {
	    // Write code here that turns the phrase above into concrete actions
	    //System.out.println(driver.getTitle());
		enterDetailsPage.getTitle();
	}
	@When("^user enters the \"([^\"]*)\"details$")
	public void user_enters_the_tc_details(String testCase) throws Exception {
	    // Write code here that turns the phrase above into concrete actions
		JsonReader reader = new JsonReader();

        JSONObject data = reader.getJsonData(testCase);

        // STORE COMPLETE JSON
        testContextSetup.testData = data;

        System.out.println("Loaded Data : "
                + testContextSetup.testData);

        String name=testContextSetup.testData.get("name").toString();
        String email=testContextSetup.testData.get("email").toString();
        String password=testContextSetup.testData.get("password").toString();
        
        
        enterDetailsPage.enterName(name);
        enterDetailsPage.enterEmail(email);
        enterDetailsPage.enterPassword(password);
	    
	}
	@When("click on submit button")
	public void click_on_submit_button() {
	    // Write code here that turns the phrase above into concrete actions
		enterDetailsPage.submitButton();
	}
	@Then("the form get submitted successfully displayed.")
	public void the_form_get_submitted_successfully_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		enterDetailsPage.checkMessage();
	}
}
