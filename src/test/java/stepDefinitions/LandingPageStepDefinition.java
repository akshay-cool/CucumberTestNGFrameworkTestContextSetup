package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class LandingPageStepDefinition {
	
	public WebDriver driver;
    public String offerPageProductName;
    public String landingPageProductName;
    LandingPage landingPage;
    TestContextSetup testContextSetup;
    
    public LandingPageStepDefinition(TestContextSetup testContextSetup) {
    	this.testContextSetup=testContextSetup;
    	this.landingPage=testContextSetup.pageObjectManager.getLandingPage();
    }
	@Given("User is on GreenCart landing page")
	public void user_is_on_green_cart_landing_page() {
	    // Write code here that turns the phrase above into concrete actions
	    //WebDriverManager.chromedriver().setup();
	    //testContextSetup.driver=new ChromeDriver();
	    //testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		System.out.println("GreenCart landing page stepdefinition");
	    
	}
	@When("^user search with Shortname (.+) and extracted actual name of product$")
	public void user_search_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		//LandingPage landingPage=new LandingPage(testContextSetup.driver);
	
		landingPage.searchItem(shortName);
		
		//testContextSetup.driver.findElement(By.cssSelector("input[type='search']")).sendKeys(shortName);
	    Thread.sleep(2000);
	    
	    //String extractedText=testContextSetup.driver.findElement(By.cssSelector("h4[class='product-name']")).getText();
	    //System.out.println("the text grabbed is" +extractedText);
	    
	    //testContextSetup.landingPageProductName=extractedText.split("-")[0].trim();
	    testContextSetup.landingPageProductName=landingPage.getProductName().split("-")[0].trim();
	    System.out.println("The splitted text is," +testContextSetup.landingPageProductName);
	}
	
	@When("added {string} items of selected product to the cart")
	public void added_items_of_selected_product_to_the_cart(String quantity) {
	    // Write code here that turns the phrase above into concrete actions
		
		landingPage.incrementQuantity(Integer.parseInt(quantity));
	    landingPage.addToCart();
	}
}
