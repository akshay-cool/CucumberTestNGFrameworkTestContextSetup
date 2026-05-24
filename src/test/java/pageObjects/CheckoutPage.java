package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.TestContextSetup;

public class CheckoutPage {

	
	private By cartIcon=By.cssSelector("a[class='cart-icon']");
	private By proceedToCheckout=By.xpath("//button[text()='PROCEED TO CHECKOUT']");
	private By promoButton=By.xpath("//button[@class='promoBtn']");
	private By placeOrder=By.xpath("//button[text()='Place Order']");

	
	public WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	
	public void cartIcon() {
		driver.findElement(cartIcon).click();
	}
	
	public void proceedToCheckout() {
		driver.findElement(proceedToCheckout);
	}
	
	public boolean verifyPromoButton() {
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(promoButton));
		return driver.findElement(promoButton).isDisplayed();
	}
	
	public boolean verifyPlaceOrderButton() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(promoButton));
		return driver.findElement(placeOrder).isDisplayed();
	}
	
	
	
	
}

