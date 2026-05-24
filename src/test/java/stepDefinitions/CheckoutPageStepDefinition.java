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
import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition {
	
	public WebDriver driver;
    public String offerPageProductName;
    public String landingPageProductName;
    public CheckoutPage checkoutPage;
    TestContextSetup testContextSetup;
    
    public CheckoutPageStepDefinition(TestContextSetup testContextSetup) {
    	this.testContextSetup=testContextSetup;
    	this.checkoutPage=testContextSetup.pageObjectManager.getCheckoutPage();
    }
    @Then("^user proceeds to checkout and validate the (.+) items in checkout page$")
    public void user_proceeds_to_checkout_and_validate_the_tom_items_in_checkout_page(String name) throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
    	
    	checkoutPage.cartIcon();
    	Thread.sleep(2000);
    	checkoutPage.proceedToCheckout();
    	
    	
        
    }
    @Then("validate user has ability to enter promo code and place the order")
    public void validate_user_has_ability_to_enter_promo_code_and_place_the_order() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
    	Thread.sleep(2000);
    	
    	Assert.assertTrue(checkoutPage.verifyPromoButton());
    	Assert.assertTrue(checkoutPage.verifyPlaceOrderButton());
       
    }


	
}
