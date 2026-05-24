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
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OffersPageStepDefinition {
	
	TestContextSetup testContextSetup;
    public String offerPageProductName;
    public PageObjectManager pageObjectManager;
    
	public OffersPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
	}
	
	@Then("^user searched for (.+) shortname in offers page to check if product exist$")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) {
	    // Write code here that turns the phrase above into concrete actions
	 //LandingPage landingPage=new LandingPage(testContextSetup.driver);
	   LandingPage landingPage=testContextSetup.pageObjectManager.getLandingPage();
	 OffersPage offersPage=testContextSetup.pageObjectManager.getOffersPage();
	 //testContextSetup.driver.findElement(By.xpath("//a[@class='cart-header-navlink'][1]")).click();
	 landingPage.clickTopDeals();
	 //Set<String> window=testContextSetup.driver.getWindowHandles();
	 //Iterator<String> it=window.iterator();
	 //while(it.hasNext()){
		// testContextSetup.driver.switchTo().window(it.next());
	 //}
	 testContextSetup.genericUtils.switchWindowToChild();
	 
	 //testContextSetup.driver.findElement(By.cssSelector("input[id='search-field']")).sendKeys(shortName);
	 offersPage.searchItem(shortName);
	 //offerPageProductName=testContextSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	 offerPageProductName=offersPage.getProductName();
	}
	
	@Then("validate product name in offers page matches with Landing Page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	    // Write code
		
		Assert.assertEquals(offerPageProductName,testContextSetup.landingPageProductName);
	}
}
