
package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

	public LandingPage landingPage;
	public OffersPage offersPage;
	public WebDriver driver;
	public CheckoutPage checkoutPage;
	public EnterDetailsPage enterDetailsPage;
	
	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	public LandingPage getLandingPage() {
		landingPage=new LandingPage(driver);
		return landingPage;
	}
	
	//as we are returning the object so passed the Class name as return type
	public  OffersPage getOffersPage() {
		offersPage=new OffersPage(driver);
		return offersPage;
	}
	
	public CheckoutPage getCheckoutPage() {
		checkoutPage=new CheckoutPage(driver);
		return checkoutPage;
	}
	
	public EnterDetailsPage getEnterDetailsPage() {
		enterDetailsPage=new EnterDetailsPage(driver);
		return enterDetailsPage;
		
	}
}